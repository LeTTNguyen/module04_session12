package com.ra.model.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductRequestDto {
    private String name;
    private String description;
    private double price;
    private String size;
    private String toppings;
}
