package com.ismmumbai.config;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

import java.net.URI;

import static org.junit.jupiter.api.Assertions.*;

class R2ConfigTest {

    @Test
    void resolveEndpointHandlesAccountIdUrlsAndWhitespace() {
        assertEquals(
                URI.create("https://abc123def456.r2.cloudflarestorage.com"),
                R2Config.resolveEndpoint("  abc123def456  ")
        );
        assertEquals(
                URI.create("https://abc123def456.r2.cloudflarestorage.com"),
                R2Config.resolveEndpoint("https://abc123def456.r2.cloudflarestorage.com/ismaa-mumbai")
        );
        assertEquals(
                URI.create("https://abc123def456.eu.r2.cloudflarestorage.com"),
                R2Config.resolveEndpoint("https://abc123def456.eu.r2.cloudflarestorage.com")
        );
    }

    @Test
    void r2ClientDisablesChunkedEncodingAndEnablesPathStyle() {
        R2Config config = new R2Config();
        ReflectionTestUtils.setField(config, "accountId", "  abc123def456  ");
        ReflectionTestUtils.setField(config, "accessKey", "  test-access-key  ");
        ReflectionTestUtils.setField(config, "secretKey", "  test-secret-key  ");

        S3Configuration s3Config = R2Config.buildServiceConfiguration();
        assertTrue(s3Config.pathStyleAccessEnabled());
        assertFalse(s3Config.chunkedEncodingEnabled());

        try (S3Client client = config.r2S3Client()) {
            assertEquals(
                    URI.create("https://abc123def456.r2.cloudflarestorage.com"),
                    client.serviceClientConfiguration().endpointOverride().orElseThrow()
            );
            assertEquals("auto", client.serviceClientConfiguration().region().id());
        }
    }
}
