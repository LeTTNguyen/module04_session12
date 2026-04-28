package com.ra.service;

import com.ra.exception.ProductNotFoundException;
import com.ra.mapper.ProductMapper;
import com.ra.model.dto.request.ProductRequestDto;
import com.ra.model.dto.response.ProductResponseDto;
import com.ra.model.entity.Product;
import com.ra.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productMapper.toProductResponseDtoList(productRepository.findAll());
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        Product product =  productRepository.findById(id).orElseThrow(()->new ProductNotFoundException(id));
        return productMapper.toProductResponseDto(product);
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        Product product = productMapper.toEntity(productRequestDto);
        productRepository.save(product);
        return productMapper.toProductResponseDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto) {
        Product existing = productRepository.findById(id).orElseThrow(()->new ProductNotFoundException(id));
        productMapper.updateEntityFromDto(productRequestDto,existing);
        productRepository.save(existing);
        return productMapper.toProductResponseDto(existing);
    }

    @Override
    public void deleteProductById(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }
}
