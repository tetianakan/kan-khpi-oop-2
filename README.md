# Lab 07: Interfaces

## Variant

Variant 5: project collaboration tools.

## Contracts

- `Assignable` describes items that can be assigned to a project member.
- `Commentable` describes items that can receive comments.

## Classes

- `TaskCard` implements `Assignable` and `Commentable`.
- `BugReport` implements `Assignable` and `Commentable`.
- `ReviewNote` implements `Commentable`.

## What Is Demonstrated

- interface-based design;
- one class implementing several independent contracts;
- client code working through interface types;
- uniform processing of different objects through the same interface;
- compact JUnit 5 tests for interface contracts and concrete behavior.

## Commands

```bash
mvn test
```

If Maven is not available in `PATH`, run it from the IntelliJ installation:

```bash
..\plugins\maven\lib\maven3\bin\mvn.cmd test
```
