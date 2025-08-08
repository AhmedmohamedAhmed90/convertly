package com.example.convertly.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ConversionResponse {
    private double result;
    private String formula;
    private String status;
}