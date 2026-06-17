# Lab 05 Report

## Variant and Domain

Variant 5: urban infrastructure.

The implemented hierarchy is:

```text
Building -> PublicBuilding -> EducationalBuilding -> UniversityCampusBuilding
```

An additional branch is also implemented:

```text
PublicBuilding -> MedicalBuilding
```

## Why This Hierarchy Is Semantically Valid

The hierarchy is based on the relationship "is a kind of". A public building is a specialized building because it has all general building characteristics and also serves a public function. An educational building is a specialized public building because it is open for an educational institution. A university campus building is a specialized educational building because it belongs to a faculty or campus unit and contains laboratories.

`MedicalBuilding` is a separate branch because it is also a public building, but its purpose is medical service rather than education.

## Role of Each Level

- `Building` stores general infrastructure data: address and number of floors.
- `PublicBuilding` adds public-service data: service type and average daily visitors.
- `EducationalBuilding` adds educational data: institution name and classroom count.
- `UniversityCampusBuilding` adds university-specific data: faculty name and laboratory count.
- `MedicalBuilding` adds medical data: department count and emergency-service availability.

## Own State Added by Each Class

- `Building`: `address`, `floors`.
- `PublicBuilding`: `serviceType`, `dailyVisitors`.
- `EducationalBuilding`: `institutionName`, `classrooms`.
- `UniversityCampusBuilding`: `facultyName`, `laboratories`.
- `MedicalBuilding`: `departmentCount`, `hasEmergencyService`.

## JOL Analysis

The JOL output for `UniversityCampusBuilding` is stored in:

```text
docs/jol/university-campus-building-layout.txt
```

The output shows that one object contains fields declared across all hierarchy levels. For the tested object JOL reports an instance size of 48 bytes. The subclass does not contain a separate parent object inside itself; inherited fields and subclass fields form one runtime object layout.

## Additional Task: Lab 02 Model Analysis

The previous sports-section model contains several entities: `SportsCenter`, `SportsSection`, `Student`, `Coach`, `SectionEnrollment`, and `TrainingSession`. Most relationships there are not inheritance relationships. For example, a sports center has sections, students, coaches, enrollments, and training sessions. A training session is not a kind of section, and an enrollment is not a kind of student.

A limited generalization could be introduced for `Student` and `Coach` through a shared base class such as `Person`, because both represent people with identifiers and full names. However, in the current lab this was not added to the sports-section model because lab05 requires a separate inheritance hierarchy for variant 5 from the new assignment list.

For a simplified library model, `LibraryItem` is a reasonable base type for `Book`, `Magazine`, `Newspaper`, and `EBook`. Shared state could include inventory number, title, publication year, and availability. Derived classes would keep their own state: author for `Book`, issue number for `Magazine`, date for `Newspaper`, and file format or download size for `EBook`. The UML sketch for this additional task is stored in `docs/lab05/library-generalization.puml`.

## Conclusions

Inheritance increased the object state gradually: each level added its own fields while keeping access to inherited fields and behavior. Constructor chaining with `super(...)` keeps initialization ordered from the general class to the specialized class. Method overriding allows each subclass to extend the textual description without duplicating the full logic of parent classes.
