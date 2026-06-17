# Lab 04: TestNG

## Variant

Variant 5: university sports section accounting.

## Goal

The project demonstrates TestNG tests for the model from the previous labs. The domain model contains a sports center, sports sections, students, coaches, enrollments, and training sessions.

## Project Structure

- `src/main/java` contains the domain model.
- `src/test/java` contains TestNG tests.
- `testng.xml` configures grouped execution.
- `pom.xml` configures TestNG, Maven Surefire, and JaCoCo.

## What Is Tested

- Creating students, coaches, sections, enrollments, and training sessions.
- Registering sections, students, and coaches in a sports center.
- Enrolling a registered student into a registered section.
- Rejecting duplicate enrollment.
- Rejecting enrollment into a full section.
- Rejecting unregistered students, sections, and coaches.
- Scheduling training only for a matching coach and section.
- Parameterized checks through `@DataProvider`.

## TestNG Features Used

- `@BeforeMethod` creates a clean fixture before each test.
- `@DataProvider` checks several valid students and coaches without duplicated test code.
- Test groups: `smoke`, `domain`, `negative`, `data`, and `relation`.
- `testng.xml` explicitly lists groups and test classes.
- `dependsOnMethods` is used once as a demonstration of a test dependency.

## JUnit Jupiter vs TestNG

JUnit Jupiter is convenient for simple, direct unit tests and is commonly organized through annotations and IDE or Maven discovery. TestNG makes test suite organization more explicit: groups, priorities, dependencies, data providers, and `testng.xml` are first-class parts of the workflow. In this lab the same sports section model is tested with TestNG so the difference is visible in the test organization, not in the domain logic.

Dependencies between tests should be used carefully. They make sense for demonstration or high-level workflow checks, but most unit tests should stay independent and reproducible.

## Coverage

JaCoCo is configured in Maven. After running tests, the coverage report is generated at:

```text
target/site/jacoco/index.html
```

## Commands

```bash
mvn test
mvn verify
```

If Maven is not available in `PATH`, run it from the IntelliJ installation:

```bash
..\plugins\maven\lib\maven3\bin\mvn.cmd test
..\plugins\maven\lib\maven3\bin\mvn.cmd verify
```
