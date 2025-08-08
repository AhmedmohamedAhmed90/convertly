package com.example.convertly.service;

import com.example.convertly.enums.LengthUnit;
import com.example.convertly.model.ConversionResponse;
import org.springframework.stereotype.Service;

@Service
public class LengthService {
    
    public ConversionResponse convert(String fromUnit, String toUnit, double value) {
        LengthUnit from = LengthUnit.valueOf(fromUnit);
        LengthUnit to = LengthUnit.valueOf(toUnit);
        
        double result = convertLength(from, to, value);
        String formula = generateFormula(from, to, value, result);
        
        return new ConversionResponse(result, formula, "success");
    }
    
    private double convertLength(LengthUnit from, LengthUnit to, double value) {
        
        double meters = toMeters(from, value);
        
        return fromMeters(to, meters);
    }
    
    private double toMeters(LengthUnit from, double value) {
        return switch (from) {
            case METER -> value;
            case KILOMETER -> value * 1000;
            case MILE -> value * 1609.344;
            case INCH -> value * 0.0254;
            case FOOT -> value * 0.3048;
        };
    }
    
    private double fromMeters(LengthUnit to, double meters) {
        return switch (to) {
            case METER -> meters;
            case KILOMETER -> meters / 1000;
            case MILE -> meters / 1609.344;
            case INCH -> meters / 0.0254;
            case FOOT -> meters / 0.3048;
        };
    }
    
    private String generateFormula(LengthUnit from, LengthUnit to, double value, double result) {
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
