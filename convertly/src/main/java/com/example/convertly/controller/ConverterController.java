package com.example.convertly.controller;

import com.example.convertly.model.ConversionRequest;
import com.example.convertly.model.ConversionResponse;
import com.example.convertly.service.ConversionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Unit Converter API", description = "REST API for converting units across different measurement categories")
public class ConverterController {
    
    private final ConversionService conversionService;
    private static final String HISTORY_SESSION_KEY = "conversionHistory";

   

    @PostMapping("/convert")
    @Operation(summary = "Convert units", description = "Converts a value from one unit to another within the same category and stores the conversion in session history.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Conversion successful",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = ConversionResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid request or conversion error"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ConversionResponse> convert(
            @Valid @RequestBody 
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Conversion request",
                required = true,
                content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = ConversionRequest.class),
                    examples = @ExampleObject(value = "{\"category\": \"temperature\", \"fromUnit\": \"celsius\", \"toUnit\": \"fahrenheit\", \"value\": 25}"))
            ) ConversionRequest request,
            HttpSession session) {
        ConversionResponse response = conversionService.convert(request);
        // Store in session history
        List<ConversionHistoryItem> history = (List<ConversionHistoryItem>) session.getAttribute(HISTORY_SESSION_KEY);
        if (history == null) {
            history = new ArrayList<>();
        }
        history.add(new ConversionHistoryItem(request, response));
        session.setAttribute(HISTORY_SESSION_KEY, history);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    @Operation(summary = "Get session conversion history", description = "Returns the current session's conversion history as JSON.")
    @ApiResponse(responseCode = "200", description = "Session conversion history as JSON",
        content = @Content(mediaType = "application/json"))
    public ResponseEntity<List<ConversionHistoryItem>> getHistory(HttpSession session) {
        List<ConversionHistoryItem> history = (List<ConversionHistoryItem>) session.getAttribute(HISTORY_SESSION_KEY);
        if (history == null) {
            history = new ArrayList<>();
        }
        return ResponseEntity.ok(history);
    }

    @GetMapping("/categories")
    @Operation(summary = "Get categories", description = "Returns all available unit categories")
    @ApiResponse(responseCode = "200", description = "List of categories",
        content = @Content(mediaType = "application/json",
            examples = @ExampleObject(value = "[\"temperature\", \"length\", \"weight\", \"time\"]")))
    public ResponseEntity<List<String>> getCategories() {
        List<String> categories = conversionService.getCategories();
        return ResponseEntity.ok(categories);
    }
    
    @GetMapping("/units")
    @Operation(summary = "Get units by category", description = "Returns a list of supported units for a given category")
    @ApiResponse(responseCode = "200", description = "List of units for the category",
        content = @Content(mediaType = "application/json",
            examples = @ExampleObject(value = "[\"celsius\", \"fahrenheit\", \"kelvin\"]")))
    public ResponseEntity<List<String>> getUnits(
            @Parameter(description = "Category name", example = "temperature") 
            @RequestParam String category) {
        List<String> units = conversionService.getUnits(category);
        return ResponseEntity.ok(units);
    }
    
    @GetMapping("/sample-payload")
    @Operation(summary = "Get sample payload", description = "Returns a sample request body to help developers test the /convert endpoint")
    @ApiResponse(responseCode = "200", description = "Sample request payload",
        content = @Content(mediaType = "application/json",
            examples = @ExampleObject(value = "{\"category\": \"temperature\", \"fromUnit\": \"celsius\", \"toUnit\": \"fahrenheit\", \"value\": 25}")))
    public ResponseEntity<Map<String, Object>> getSamplePayload() {
        Map<String, Object> sample = conversionService.getSamplePayload();
        return ResponseEntity.ok(sample);
    }
    
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Simple health check to confirm the service is running")
    @ApiResponse(responseCode = "200", description = "Service status",
        content = @Content(mediaType = "application/json",
            examples = @ExampleObject(value = "{\"status\": \"Unit Converter API is up and running\"}")))
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = Map.of("status", "Unit Converter API is up and running");
        return ResponseEntity.ok(response);
    }

    @Data
    public static class ConversionHistoryItem {
        private final ConversionRequest request;
        private final ConversionResponse response;
    }
}
