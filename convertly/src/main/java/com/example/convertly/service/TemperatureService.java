package com.example.convertly.service;

import com.example.convertly.enums.TemperatureUnit;
import com.example.convertly.model.ConversionResponse;
import org.springframework.stereotype.Service;

@Service
public class TemperatureService {
    
    public ConversionResponse convert(String fromUnit, String toUnit, double value) {
        TemperatureUnit from = TemperatureUnit.valueOf(fromUnit);
        TemperatureUnit to = TemperatureUnit.valueOf(toUnit);
        
        double result = convertTemperature(from, to, value);
        String formula = generateFormula(from, to, value, result);
        
        return new ConversionResponse(result, formula, "success");
    }
    
    private double convertTemperature(TemperatureUnit from, TemperatureUnit to, double value) {
        double celsius = toCelsius(from, value);
        
        return fromCelsius(to, celsius);
    }
    
    private double toCelsius(TemperatureUnit from, double value) {
        return switch (from) {
            case CELSIUS -> value;
            case FAHRENHEIT -> (value - 32) * 5.0 / 9.0;
            case KELVIN -> value - 273.15;
        };
    }
    
    private double fromCelsius(TemperatureUnit to, double celsius) {
        return switch (to) {
            case CELSIUS -> celsius;
            case FAHRENHEIT -> celsius * 9.0 / 5.0 + 32;
            case KELVIN -> celsius + 273.15;
        };
    }
    
    private String generateFormula(TemperatureUnit from, TemperatureUnit to, double value, double result) {
        if (from == to) {
            return String.format("%.1f°%s = %.1f°%s (no conversion needed)", 
                value, from.name().charAt(0) + from.name().substring(1).toLowerCase(),
                result, to.name().charAt(0) + to.name().substring(1).toLowerCase());
        }
        
        return switch (from) {
            case CELSIUS -> switch (to) {
                case FAHRENHEIT -> String.format("(%.1f°C × 9/5) + 32 = %.1f°F", value, result);
                case KELVIN -> String.format("%.1f°C + 273.15 = %.1fK", value, result);
                default -> String.format("%.1f°C = %.1f°C", value, result);
            };
            case FAHRENHEIT -> switch (to) {
                case CELSIUS -> String.format("(%.1f°F - 32) × 5/9 = %.1f°C", value, result);
                case KELVIN -> String.format("(%.1f°F - 32) × 5/9 + 273.15 = %.1fK", value, result);
                default -> String.format("%.1f°F = %.1f°F", value, result);
            };
            case KELVIN -> switch (to) {
                case CELSIUS -> String.format("%.1fK - 273.15 = %.1f°C", value, result);
                case FAHRENHEIT -> String.format("(%.1fK - 273.15) × 9/5 + 32 = %.1f°F", value, result);
                default -> String.format("%.1fK = %.1fK", value, result);
            };
        };
    }
}
