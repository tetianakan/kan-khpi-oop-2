# Lab 08: File I/O, Serialization, and Exceptions

## Variant

Variant 5: project collaboration tools.

## Domain Model

- `TaskCard` describes a project task with status, assignee, and estimate.
- `BugReport` describes a defect with status, severity, reproducibility, and assignee.
- `ReviewNote` describes a code review comment bound to a file and line.
- `ProjectWorkspace` stores all project items and prevents duplicated identifiers.

## Persistence

Text format uses one item per line. The first field is the item type:

```text
TASK;id;title;status;assignee;estimateHours
BUG;id;title;status;severity;reproducible;assignee
REVIEW;id;filePath;lineNumber;status;author;message
```

Binary persistence serializes the whole `ProjectWorkspace` object.

## Commands

```bash
mvn test
```

If Maven is not available in `PATH`, run it from the IntelliJ installation:

```bash
..\plugins\maven\lib\maven3\bin\mvn.cmd test
```
