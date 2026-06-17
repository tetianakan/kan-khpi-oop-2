# Lab 06: Polymorphism with Abstract Classes

## Variant

Variant 5: delivery methods.

## Hierarchy

```text
DeliveryMethod
├── CourierDelivery
├── ParcelLockerDelivery
└── DroneDelivery
```

## What Is Demonstrated

- abstract base class with shared delivery state;
- three concrete subclasses;
- abstract polymorphic method `calculatePrice(double weightKg, int distanceKm)`;
- method overriding with `@Override`;
- uniform processing through `DeliveryMethod[]`;
- JUnit 5 tests for the shared contract and subclass-specific behavior.

## Commands

```bash
mvn test
mvn exec:java -Dexec.mainClass=ua.khpi.oop.lab06.demo.Main
```

If Maven is not available in `PATH`, run it from the IntelliJ installation:

```bash
..\plugins\maven\lib\maven3\bin\mvn.cmd test
```
