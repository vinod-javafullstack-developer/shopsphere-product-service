package com.product_service.product_service.service;
import com.product_service.product_service.dto.CategoryDto;


import java.util.List;

public interface CategoryService {

    public List<CategoryDto> findAll();
    public CategoryDto findById (long id);
    public CategoryDto findByCategoryId (long id);
    public CategoryDto findByName (String name);

}
