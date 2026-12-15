package com.ismmumbai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.http.urlconnection.UrlConnectionHttpClient;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

import java.net.URI;

@Configuration
public class R2Config {

    @Value("${r2.account-id:}")
    private String accountId;

    @Value("${r2.access-key:}")
    private String accessKey;

    @Value("${r2.secret-key:}")
    private String secretKey;

    @Bean
    @ConditionalOnProperty(name = "storage.provider", havingValue = "r2")
    public S3Client r2S3Client() {
        return S3Client.builder()
                .endpointOverride(resolveEndpoint(accountId))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(trim(accessKey), trim(secretKey))))
                .region(Region.of("auto"))
                .serviceConfiguration(buildServiceConfiguration())
                .httpClient(UrlConnectionHttpClient.create())
                .build();
    }

    static S3Configuration buildServiceConfiguration() {
        return S3Configuration.builder()
                .pathStyleAccessEnabled(true)
                .chunkedEncodingEnabled(false)
                .build();
    }

    static URI resolveEndpoint(String rawAccountId) {
        String clean = trim(rawAccountId);
        if (clean.startsWith("https://")) {
            clean = clean.substring("https://".length());
        } else if (clean.startsWith("http://")) {
            clean = clean.substring("http://".length());
        }
        int slashIdx = clean.indexOf('/');
        if (slashIdx >= 0) {
            clean = clean.substring(0, slashIdx);
        }
        String host = clean.contains("r2.cloudflarestorage.com")
                ? clean
                : clean + ".r2.cloudflarestorage.com";
        return URI.create("https://" + host);
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
