package com.product_service.product_service.service;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface S3Service {
   public String uploadImage(MultipartFile file) throws IOException;
}