package com.ismmumbai.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Optional;
import java.util.UUID;

@Service
public class R2StorageService {

    @Value("${storage.provider:local}")
    private String storageProvider;

    @Value("${storage.local-dir:uploads}")
    private String localDir;

    @Value("${r2.bucket:ismaa-mumbai}")
    private String bucket;

    @Value("${r2.public-url:}")
    private String publicUrl;

    private final Optional<S3Client> s3Client;

    public R2StorageService(Optional<S3Client> s3Client) {
        this.s3Client = s3Client;
    }

    /**
     * Uploads a multipart file either to local disk (/uploads/...) or Cloudflare R2.
     */
    public String upload(MultipartFile file) {
        String key = buildKey(file.getOriginalFilename());

        if ("r2".equalsIgnoreCase(storageProvider)) {
            return uploadToR2(file, key);
        }
        return saveLocally(file, key);
    }

    private String saveLocally(MultipartFile file, String key) {
        try {
            Path dir = Paths.get(localDir, "cms").toAbsolutePath().normalize();
            Files.createDirectories(dir);
            Path target = dir.resolve(key).normalize();
            if (!target.startsWith(dir)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid file path");
            }
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }
            return "/uploads/cms/" + key;
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Local file upload failed: " + e.getMessage());
        }
    }

    private String uploadToR2(MultipartFile file, String key) {
        S3Client client = s3Client.orElseThrow(() -> new ResponseStatusException(
                HttpStatus.INTERNAL_SERVER_ERROR, "R2 storage client is not configured."));
        String cleanBucket = bucket == null ? "" : bucket.trim();
        String cleanPublicUrl = publicUrl == null ? "" : publicUrl.trim();
        if (cleanPublicUrl.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "R2_PUBLIC_URL is not configured.");
        }
        try {
            byte[] bytes = file.getBytes();
            String contentType = file.getContentType() != null
                    ? file.getContentType()
                    : "application/octet-stream";
            client.putObject(
                    PutObjectRequest.builder()
                            .bucket(cleanBucket)
                            .key(key)
                            .contentType(contentType)
                            .contentLength((long) bytes.length)
                            .build(),
                    RequestBody.fromBytes(bytes)
            );
        } catch (software.amazon.awssdk.services.s3.model.S3Exception e) {
            String hint = e.statusCode() == 403
                    ? " — Verify R2 API Token permissions (Object Read & Write or Admin Read & Write), R2_BUCKET, and R2_ACCOUNT_ID."
                    : "";
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "R2 upload failed: " + e.getMessage() + hint);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "File upload failed: " + e.getMessage());
        }

        String base = cleanPublicUrl.endsWith("/")
                ? cleanPublicUrl.substring(0, cleanPublicUrl.length() - 1)
                : cleanPublicUrl;
        return base + "/" + key;
    }

    private static String buildKey(String originalFilename) {
        String ext = "";
        if (StringUtils.hasText(originalFilename)) {
            int dot = originalFilename.lastIndexOf('.');
            if (dot >= 0) {
                ext = originalFilename.substring(dot).replaceAll("[^a-zA-Z0-9.]", "");
            }
        }
        return UUID.randomUUID() + ext;
    }
}
