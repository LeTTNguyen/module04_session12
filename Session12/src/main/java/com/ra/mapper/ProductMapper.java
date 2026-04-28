package com.ra.mapper;

import com.ra.model.dto.request.ProductRequestDto;
import com.ra.model.dto.response.ProductResponseDto;
import com.ra.model.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponseDto toProductResponseDto(Product product);
    Product toEntity(ProductRequestDto productRequestDto);
    List<ProductResponseDto> toProductResponseDtoList(List<Product> products);
    void updateEntityFromDto(ProductRequestDto productRequestDto, @MappingTarget Product product);
}
