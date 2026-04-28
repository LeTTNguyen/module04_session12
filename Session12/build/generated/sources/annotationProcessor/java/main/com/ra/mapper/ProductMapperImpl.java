package com.ra.mapper;

import com.ra.model.dto.request.ProductRequestDto;
import com.ra.model.dto.response.ProductResponseDto;
import com.ra.model.entity.Product;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-29T00:18:42+0900",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.4.1.jar, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductResponseDto toProductResponseDto(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductResponseDto.ProductResponseDtoBuilder productResponseDto = ProductResponseDto.builder();

        productResponseDto.id( product.getId() );
        productResponseDto.name( product.getName() );
        productResponseDto.description( product.getDescription() );
        productResponseDto.price( product.getPrice() );
        productResponseDto.size( product.getSize() );
        productResponseDto.toppings( product.getToppings() );

        return productResponseDto.build();
    }

    @Override
    public Product toEntity(ProductRequestDto productRequestDto) {
        if ( productRequestDto == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.name( productRequestDto.getName() );
        product.description( productRequestDto.getDescription() );
        product.price( productRequestDto.getPrice() );
        product.size( productRequestDto.getSize() );
        product.toppings( productRequestDto.getToppings() );

        return product.build();
    }

    @Override
    public List<ProductResponseDto> toProductResponseDtoList(List<Product> products) {
        if ( products == null ) {
            return null;
        }

        List<ProductResponseDto> list = new ArrayList<ProductResponseDto>( products.size() );
        for ( Product product : products ) {
            list.add( toProductResponseDto( product ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(ProductRequestDto productRequestDto, Product product) {
        if ( productRequestDto == null ) {
            return;
        }

        product.setName( productRequestDto.getName() );
        product.setDescription( productRequestDto.getDescription() );
        product.setPrice( productRequestDto.getPrice() );
        product.setSize( productRequestDto.getSize() );
        product.setToppings( productRequestDto.getToppings() );
    }
}
