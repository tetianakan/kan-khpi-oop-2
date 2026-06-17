# REPORT

## Variant

- number: 5
- topic: project collaboration tools

## Interface Justification

`Assignable` is semantically valid because tasks and bugs in a project can be assigned to a responsible team member. This is a behavior-oriented role, not a class hierarchy relationship.

`Commentable` is semantically valid because tasks, bugs, and review notes can all receive discussion comments. These objects are different by nature, but they share the ability to collect comments.

## Contracts and Implementations

First interface:

- `Assignable`
- implementing classes: `TaskCard`, `BugReport`

Second interface:

- `Commentable`
- implementing classes: `TaskCard`, `BugReport`, `ReviewNote`

## Multiple Interface Implementation

`TaskCard` and `BugReport` implement more than one interface. This is meaningful because a task or bug can be assigned to a responsible person and can also be discussed through comments. These are independent roles, so interfaces express the model better than a single superclass.

## Client Code

Interface types are used in `ua.khpi.oop.lab07.demo.Main`:

- `Assignable[]` processes task and bug assignments through the same contract.
- `Commentable[]` processes task, bug, and review-note comments through the same contract.
- one `TaskCard` object is used through both `Assignable` and `Commentable` references.

## Additional Task

The previous delivery-method model from lab06 could also benefit from interface-based redesign. For example, `CourierDelivery`, `ParcelLockerDelivery`, and `DroneDelivery` can implement a `PricedDelivery` interface with `calculatePrice(...)`. `DroneDelivery` could additionally implement `RangeLimited`, because range checks are specific to drone delivery. This would make capabilities explicit without forcing every delivery class to share unrelated behavior.

The UML sketch for this additional task is stored in `docs/lab07/delivery-interface-redesign.puml`.

## Final Conclusion

The model demonstrates that interfaces are useful when different classes share capabilities rather than one strict inheritance chain. `Assignable` and `Commentable` keep client code flexible and allow objects to be used through the roles they support.
