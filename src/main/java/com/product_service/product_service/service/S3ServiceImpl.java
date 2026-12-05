package com.product_service.product_service.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;


    @Service
    public class S3ServiceImpl implements S3Service{


        private final S3Client s3Client;

        @Value("${bucket-name}")
        private String bucketName;

        public S3ServiceImpl(S3Client s3Client) {
            this.s3Client = s3Client;
        }

        public String uploadImage(MultipartFile file) throws IOException {

            String fileName = UUID.randomUUID() + "_" +
                    file.getOriginalFilename();

            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key("products/" + fileName)
                    .contentType(file.getContentType())
                    .build();

            s3Client.putObject(
                    request,
                    RequestBody.fromInputStream(
                            file.getInputStream(),
                            file.getSize()
                    )
            );

            return "products/" + fileName;
        }
    }
