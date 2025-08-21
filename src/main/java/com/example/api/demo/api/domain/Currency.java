package com.example.api.demo.api.domain;

public enum Currency {
    ZAR("R"),
    USD("$");

    private final String symbol;

    Currency(String symbol){
        this.symbol = symbol;
    }

    public String getSymbol(){
        return this.symbol;
    }
}
