package com.example.api.demo.api.domain;

import lombok.Getter;
import lombok.Builder;

import java.math.BigDecimal;
import java.math.BigInteger;

@Getter
@Builder(toBuilder = true)
public class Product {
    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final Currency currency;
    private final BigInteger quantity;
}
