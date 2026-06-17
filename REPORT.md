# REPORT

## Variant

- number: 5
- topic: delivery methods

## Abstract Class Justification

`DeliveryMethod` is a semantically valid abstract base class because courier delivery, parcel locker delivery, and drone delivery are all specialized ways to deliver an order. The base type is too general to instantiate directly, but it can store shared delivery state and define a common contract for calculating delivery price.

## Shared State and Behavior

Fields moved to the base class:

- `methodId`
- `destinationCity`
- `baseFee`
- `active`

Concrete methods in the base class:

- `summary()`
- `deactivate()`
- getters for shared state
- shared validation of package weight and distance

Abstract method of the common contract:

```java
public abstract double calculatePrice(double weightKg, int distanceKm);
```

## Subclass Specialization

- `CourierDelivery` adds courier name and express mode. Its price depends on base fee, distance, weight, and express surcharge.
- `ParcelLockerDelivery` adds locker identifier and storage days. Its price depends on base fee, weight, and storage fee.
- `DroneDelivery` adds max flight range and battery reserve. Its price depends on base fee, distance, weight, and drone-specific air-rate logic.

## Polymorphic Client Code

Polymorphism is demonstrated in `ua.khpi.oop.lab06.demo.Main`. The program stores all delivery objects in a `DeliveryMethod[]` array and calls `calculatePrice(...)` through the base type without checking concrete subclasses.

## Additional Task

The earlier sports-section model can support a polymorphic abstraction for people. `Student` and `Coach` can be treated as specialized forms of an abstract `SportsPerson`, because both have an identifier, full name, and can provide a role-specific display description. A possible abstract method is `roleDescription()`. This abstraction is reasonable for shared person-related behavior, but it should not be forced onto entities such as `SportsSection`, `TrainingSession`, or `SectionEnrollment`, because those are not kinds of people.

The UML sketch for this additional task is stored in `docs/lab06/sports-person-abstraction.puml`.

## Final Conclusion

The model demonstrates subtype polymorphism: the same operation, `calculatePrice(...)`, is invoked through the abstract type `DeliveryMethod`, but each concrete delivery method calculates the result according to its own rules. This keeps client code compact and moves behavior to the classes that own the domain logic.
