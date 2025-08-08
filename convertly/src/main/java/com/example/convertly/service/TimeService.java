package com.example.convertly.service;

import com.example.convertly.enums.TimeUnit;
import com.example.convertly.model.ConversionResponse;
import org.springframework.stereotype.Service;

@Service
public class TimeService {
    
    public ConversionResponse convert(String fromUnit, String toUnit, double value) {
        TimeUnit from = TimeUnit.valueOf(fromUnit);
        TimeUnit to = TimeUnit.valueOf(toUnit);
        
        double result = convertTime(from, to, value);
        String formula = generateFormula(from, to, value, result);
        
        return new ConversionResponse(result, formula, "success");
    }
    
    private double convertTime(TimeUnit from, TimeUnit to, double value) {
        double seconds = toSeconds(from, value);
        
        return fromSeconds(to, seconds);
    }
    
    private double toSeconds(TimeUnit from, double value) {
        return switch (from) {
            case SECONDS -> value;
            case MINUTES -> value * 60;
            case HOURS -> value * 3600;
            case DAYS -> value * 86400;
        };
    }
    
    private double fromSeconds(TimeUnit to, double seconds) {
        return switch (to) {
            case SECONDS -> seconds;
            case MINUTES -> seconds / 60;
            case HOURS -> seconds / 3600;
            case DAYS -> seconds / 86400;
        };
    }
    
    private String generateFormula(TimeUnit from, TimeUnit to, double value, double result) {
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
