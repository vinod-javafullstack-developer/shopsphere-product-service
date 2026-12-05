package com.product_service.product_service.service;

import com.product_service.product_service.dto.ProductDto;

import java.util.List;

public interface ProductService {
    List<ProductDto> searchProducts(String keyword);
}
