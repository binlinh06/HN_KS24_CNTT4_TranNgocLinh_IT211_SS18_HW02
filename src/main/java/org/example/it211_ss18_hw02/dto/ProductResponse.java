package org.example.it211_ss18_hw02.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductResponse {
    public Long id;
    public String name;
    public String description;
    public BigDecimal price;
    public String size;
    public String toppings;
}