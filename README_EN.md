# Fruit Supermarket Pricing

[中文](README.md)

A Java 8 object-oriented supermarket fruit pricing and promotion project built with Maven and JUnit 5 using Test-Driven Development (TDD).

## Key Design Highlights

- **Extensible Product Modeling**: Base `Good` model with `Fruit` subclass, `Category` enum, and immutable `ShoppingCartItem`; adding new fruit varieties requires zero changes to core checkout logic.
- **High-Precision Monetary Calculation**: Uses `BigDecimal` end-to-end with centralized default prices, scale, and rounding mode (`HALF_UP`) in `CalculateConstant` to eliminate magic numbers and floating-point precision issues.
- **Flexible Item-Level Discounts**: Supports adding, updating, removing, and combining percentage discounts across single or multiple products.
- **Pluggable Order-Level Promotion Strategies**: Combines the Template Method and Strategy patterns (`AbstractPricingStrategy`, `NormalPricingStrategy`, `ThresholdReductionStrategy`) to enforce uniform non-negative validation and cent-level rounding while supporting both single-tier and stackable threshold reductions.
- **Comprehensive JUnit 5 Test Suite**: Covers base pricing, single/multi-fruit discounts, discount switching, new fruit extensibility, boundary values (`99.99 / 100.00 / 100.01 / 101.00 / 99.995 / 200.00 / 299.99 / 300.01`), and invalid argument validation.

## Project Structure

```text
src
├── main/java/com/supermarket
│   ├── constants
│   │   └── CalculateConstant.java          # Pricing & promotion constants
│   ├── enums
│   │   └── Category.java                   # Product category enum
│   ├── model
│   │   ├── Good.java                       # Immutable base product model
│   │   ├── Fruit.java                      # Fruit product subclass
│   │   └── ShoppingCartItem.java           # Immutable cart item (product + quantity)
│   ├── strategy
│   │   ├── AbstractPricingStrategy.java    # Template-method pricing strategy base class
│   │   ├── NormalPricingStrategy.java      # Default no-promotion strategy
│   │   └── ThresholdReductionStrategy.java # Single-tier / stackable threshold reduction
│   └── service
│       └── CalculateService.java           # Checkout & promotion calculation service
└── test/java/com/supermarket/service
    └── CalculateServiceTest.java           # JUnit 5 test suite
```

## Run Tests

```bash
mvn test
```
