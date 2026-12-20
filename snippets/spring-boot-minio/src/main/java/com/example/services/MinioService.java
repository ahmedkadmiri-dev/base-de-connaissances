package com.example.services;

import com.example.config.MinioProperties;
import io.minio.*;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
public class MinioService {

    private final MinioClient minioClient;
    private final MinioProperties properties;

    public void upload(
            String objectName,
            InputStream inputStream,
            long size,
            String contentType) throws Exception {

        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(properties.getBucketName())
                        .object(objectName)
                        .stream(inputStream, size, -1)
                        .contentType(contentType)
                        .build()
        );
    }

    public InputStream download(String objectName) throws Exception {

        return minioClient.getObject(
                GetObjectArgs.builder()
                        .bucket(properties.getBucketName())
                        .object(objectName)
                        .build()
        );
    }

    public void delete(String objectName) throws Exception {

        minioClient.removeObject(
                RemoveObjectArgs.builder()
                        .bucket(properties.getBucketName())
                        .object(objectName)
                        .build()
        );
    }

    public String getPresignedUrl(String objectName, String fileName) throws Exception {

        Map<String, String> queryParams = Map.of(
                "response-content-disposition",
                "inline; filename=\"" + fileName + "\""
        );

        return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(Method.GET)
                        .bucket(properties.getBucketName())
                        .object(objectName)
                        .expiry(10, TimeUnit.MINUTES)
                        .extraQueryParams(queryParams)
                        .build()
        );
    }

    public String getPresignedDownloadUrl(String objectName, String fileName) throws Exception {

        Map<String, String> queryParams = Map.of(
                "response-content-disposition",
                "attachment; filename=\"" + fileName + "\""
        );

        return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(Method.GET)
                        .bucket(properties.getBucketName())
                        .object(objectName)
                        .expiry(10, TimeUnit.MINUTES)
                        .extraQueryParams(queryParams)
                        .build()
        );
    }
}
