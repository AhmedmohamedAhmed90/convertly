# Convertly - Unit Converter REST API

A clean and organized REST API that converts units across different measurement categories (temperature, weight, length, time).

## 🚀 Features

### Core Features
- **POST /api/v1/convert** - Convert units with detailed response
- **GET /api/v1/categories** - Get all available unit categories
- **GET /api/v1/units** - Get supported units for a category
- **GET /api/v1/sample-payload** - Get sample request for testing
- **GET /api/v1/health** - Health check endpoint
- **GET /api/v1/history** - Returns the Conversion History


### Bonus Features
- ✅ Input validation with detailed error messages
- ✅ Detailed explanations and formulas in responses
- ✅ Enum usage for type-safe code
- ✅ Swagger/OpenAPI documentation
- ✅ Comprehensive exception handling

## 📚 Supported Categories and Units

### 🌡️ Temperature
- Celsius
- Fahrenheit
- Kelvin

### 📏 Length
- Meter
- Kilometer
- Mile
- Inch
- Foot

### ⚖️ Weight
- Gram
- Kilogram
- Pound
- Ounce

### ⏱️ Time
- Seconds
- Minutes
- Hours
- Days

## 🛠️ Technology Stack

- **Java 21**
- **Spring Boot 3.5.4**
- **Spring Web MVC**
- **Spring Validation**
- **Lombok**
- **Swagger/OpenAPI 3**

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- Maven 3.6+

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd convertly
   ```

2. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```
   or
   ```bash
   mvn spring-boot:run
   ```

3. **Access the API**
   - API Base URL: `http://localhost:8080/api/v1`
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - API Docs: `http://localhost:8080/api-docs`


## 🔧 Validation Rules

- **Category**: Must be one of: temperature, length, weight, time
- **FromUnit/ToUnit**: Must be valid units for the specified category
- **Value**: Must be non-negative for weight and time units
- **Required Fields**: All fields are required

## 🚨 Error Handling

The API returns detailed error messages for:
- Invalid categories or units
- Negative values for non-negative units
- Missing required fields
- Internal server errors


## 🏗️ Project Structure

```
src/main/java/com/example/convertly/
├── controller/
│   └── ConverterController.java
├── service/
│   ├── ConversionService.java
│   ├── TemperatureService.java
│   ├── LengthService.java
│   ├── WeightService.java
│   └── TimeService.java
├── model/
│   ├── ConversionRequest.java
│   └── ConversionResponse.java
├── enums/
│   ├── Category.java
│   ├── TemperatureUnit.java
│   ├── LengthUnit.java
│   ├── WeightUnit.java
│   └── TimeUnit.java
└── exception/
    ├── InvalidUnitException.java
    └── GlobalExceptionHandler.java
```

