package com.ra.service;


import com.ra.model.dto.request.ProductRequestDto;
import com.ra.model.dto.response.ProductResponseDto;
import com.ra.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto getProductById(Long id);
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);
    ProductResponseDto updateProduct(Long id,ProductRequestDto productRequestDto);
    void deleteProductById(Long id);
}
