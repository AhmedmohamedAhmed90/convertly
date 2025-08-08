package com.example.convertly.model;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ConversionRequest {
    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "From unit is required")
    private String fromUnit;

    @NotBlank(message = "To unit is required")
    private String toUnit;

    @NotNull(message = "Value is required")
    @DecimalMin(value = "0.0", message = "Value must be non-negative for weight and time units")
    private Double value;
}
