package com.ra.model.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private double price;
    private String size;
    private String toppings;
}
