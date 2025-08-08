package com.example.convertly.service;

import com.example.convertly.enums.Category;
import com.example.convertly.enums.LengthUnit;
import com.example.convertly.enums.TemperatureUnit;
import com.example.convertly.enums.TimeUnit;
import com.example.convertly.enums.WeightUnit;
import com.example.convertly.exception.InvalidUnitException;
import com.example.convertly.model.ConversionRequest;
import com.example.convertly.model.ConversionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ConversionService {
    
    private final TemperatureService temperatureService;
    private final LengthService lengthService;
    private final WeightService weightService;
    private final TimeService timeService;

    public ConversionResponse convert(ConversionRequest request) {
        String category = request.getCategory().toUpperCase();
        String fromUnit = request.getFromUnit().toUpperCase();
        String toUnit = request.getToUnit().toUpperCase();
        double value = request.getValue();

        validateCategoryAndUnits(category, fromUnit, toUnit);

        switch (Category.valueOf(category)) {
            case TEMPERATURE:
                return temperatureService.convert(fromUnit, toUnit, value);
            case LENGTH:
                return lengthService.convert(fromUnit, toUnit, value);
            case WEIGHT:
                return weightService.convert(fromUnit, toUnit, value);
            case TIME:
                return timeService.convert(fromUnit, toUnit, value);
            default:
                throw new InvalidUnitException("Unsupported category: " + category);
        }
    }

    public List<String> getCategories() {
        return Arrays.stream(Category.values())
                .map(Category::name)
                .map(String::toLowerCase)
                .toList();
    }

    public List<String> getUnits(String category) {
        try {
            Category cat = Category.valueOf(category.toUpperCase());
            return switch (cat) {
                case TEMPERATURE -> Arrays.stream(TemperatureUnit.values())
                        .map(TemperatureUnit::name)
                        .map(String::toLowerCase)
                        .toList();
                case LENGTH -> Arrays.stream(LengthUnit.values())
                        .map(LengthUnit::name)
                        .map(String::toLowerCase)
                        .toList();
                case WEIGHT -> Arrays.stream(WeightUnit.values())
                        .map(WeightUnit::name)
                        .map(String::toLowerCase)
                        .toList();
                case TIME -> Arrays.stream(TimeUnit.values())
                        .map(TimeUnit::name)
                        .map(String::toLowerCase)
                        .toList();
            };
        } catch (IllegalArgumentException e) {
            throw new InvalidUnitException("Invalid category: " + category);
        }
    }

    public Map<String, Object> getSamplePayload() {
        return Map.of(
            "category", "temperature",
            "fromUnit", "celsius",
            "toUnit", "fahrenheit",
            "value", 25
        );
    }

    private void validateCategoryAndUnits(String category, String fromUnit, String toUnit) {
        try {
            Category.valueOf(category);
        } catch (IllegalArgumentException e) {
            throw new InvalidUnitException("Invalid category: " + category);
        }

        List<String> validUnits = getUnits(category);
        if (!validUnits.contains(fromUnit.toLowerCase())) {
            throw new InvalidUnitException("Invalid fromUnit '" + fromUnit + "' for category '" + category + "'");
        }
        if (!validUnits.contains(toUnit.toLowerCase())) {
            throw new InvalidUnitException("Invalid toUnit '" + toUnit + "' for category '" + category + "'");
        }
    }
}
