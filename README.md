# Lab 05: Inheritance

## Variant

Variant 5: urban infrastructure.

## Hierarchy

`Building -> PublicBuilding -> EducationalBuilding -> UniversityCampusBuilding`

Additional branch:

`PublicBuilding -> MedicalBuilding`

## What Is Demonstrated

- multi-level inheritance with depth 4;
- a side branch at the `PublicBuilding` level;
- own state in every class of the hierarchy;
- constructor chaining through `super(...)`;
- method overriding through `@Override`;
- `final` on the most specialized classes;
- JOL object layout analysis for `UniversityCampusBuilding`;
- compact unit tests for inherited and specialized behavior.

## Commands

```bash
mvn test
mvn exec:java -Dexec.mainClass=ua.khpi.oop.lab05.demo.Main
```

If Maven is not available in `PATH`, run it from the IntelliJ installation:

```bash
..\plugins\maven\lib\maven3\bin\mvn.cmd test
```

The JOL output is saved in:

```text
docs/jol/university-campus-building-layout.txt
```

In this workspace the JOL demo was generated with the IntelliJ runtime:

```bash
..\jbr\bin\java.exe -cp "target\classes;%USERPROFILE%\.m2\repository\org\openjdk\jol\jol-core\0.17\jol-core-0.17.jar" ua.khpi.oop.lab05.demo.Lab05JolDemo
```
