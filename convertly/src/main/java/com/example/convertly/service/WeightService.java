package com.example.convertly.service;

import com.example.convertly.enums.WeightUnit;
import com.example.convertly.model.ConversionResponse;
import org.springframework.stereotype.Service;

@Service
public class WeightService {
    
    public ConversionResponse convert(String fromUnit, String toUnit, double value) {
        WeightUnit from = WeightUnit.valueOf(fromUnit);
        WeightUnit to = WeightUnit.valueOf(toUnit);
        
        double result = convertWeight(from, to, value);
        String formula = generateFormula(from, to, value, result);
        
        return new ConversionResponse(result, formula, "success");
    }
    
    private double convertWeight(WeightUnit from, WeightUnit to, double value) {
        double grams = toGrams(from, value);
        
        return fromGrams(to, grams);
    }
    
    private double toGrams(WeightUnit from, double value) {
        return switch (from) {
            case GRAM -> value;
            case KILOGRAM -> value * 1000;
            case POUND -> value * 453.59237;
            case OUNCE -> value * 28.349523125;
        };
    }
    
    private double fromGrams(WeightUnit to, double grams) {
        return switch (to) {
            case GRAM -> grams;
            case KILOGRAM -> grams / 1000;
            case POUND -> grams / 453.59237;
            case OUNCE -> grams / 28.349523125;
        };
    }
    
    private String generateFormula(WeightUnit from, WeightUnit to, double value, double result) {
        if (from == to) {
            return String.format("%.2f %s = %.2f %s (no conversion needed)", 
                value, from.name().toLowerCase(),
                result, to.name().toLowerCase());
        }
        
        return String.format("%.2f %s = %.2f %s", 
            value, from.name().toLowerCase(),
            result, to.name().toLowerCase());
    }
}
