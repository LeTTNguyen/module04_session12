package com.ra.controller;

import com.ra.model.dto.request.ProductRequestDto;
import com.ra.model.dto.response.ApiResponse;
import com.ra.model.entity.Product;
import com.ra.service.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductServiceImpl productService;
    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.ok(ApiResponse.success(productService.getAllProducts(),"Danh sách sản phẩm",HttpStatus.OK.value()));
    }
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductRequestDto product) {
        var result =  productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(result,"Thêm thành công",HttpStatus.CREATED.value()));
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id,@RequestBody ProductRequestDto product) {
        var  result =  productService.updateProduct(id, product);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(result,"Cập nhật thành công",HttpStatus.NO_CONTENT.value()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        productService.deleteProductById(id);
        return ResponseEntity.ok(ApiResponse.success(null,"Deleted successfully",HttpStatus.OK.value()));
    }
}
