# REPORT

## Variant

- number: 5
- topic: project collaboration tools

## Model Overview

The model contains three domain classes: `TaskCard`, `BugReport`, and `ReviewNote`.
All of them implement `ProjectItem`, which provides common access to the item id,
title, status, and text export line.

`TaskCard` stores a task title, current status, assignee, and estimated work time.
`BugReport` stores a defect title, status, severity, reproducibility flag, and assignee.
`ReviewNote` stores a code review note for a concrete file line, author, message, and status.

## Container Role

`ProjectWorkspace` is the container class. It stores a collection of project items,
supports adding, viewing, searching by id, and filtering by status. It also checks
that identifiers are unique. Duplicate ids are reported through
`InvalidProjectItemException`.

## Text Format

The text file stores one project item per line. Fields are separated by semicolons.
The first field defines the type of item:

```text
TASK;id;title;status;assignee;estimateHours
BUG;id;title;status;severity;reproducible;assignee
REVIEW;id;filePath;lineNumber;status;author;message
```

String fields must not be blank and must not contain semicolons or line breaks.
This keeps the format readable and allows the program to restore objects reliably.

## Serialization

Binary persistence is implemented separately from the text format.
`ProjectWorkspaceFileManager.serialize(...)` writes the whole `ProjectWorkspace`
object with `ObjectOutputStream`. `deserialize(...)` restores it with
`ObjectInputStream`. Domain classes, the container, and `ProjectItem` are serializable.

## Exception Handling

The program handles standard file errors through `IOException`. Invalid domain data,
unknown item types, broken field counts, invalid statuses, and duplicated identifiers
are converted to `InvalidProjectItemException`. File streams use try-with-resources.

Example invalid line:

```text
TASK;TASK-1;Broken task;UNKNOWN;Olena;3
```

The status `UNKNOWN` is not part of `WorkStatus`, so text loading fails with a clear
domain exception.

## Additional Task

The model from lab07 already used project collaboration items. It is suitable for
external persistence because every item has a stable identifier and a compact set of
required fields. Text persistence is appropriate for review and debugging, while binary
serialization is useful for quickly saving and restoring the whole workspace.

## Conclusion

The implementation separates domain classes, the workspace container, file access, and
exceptions. It demonstrates text file saving/loading, binary serialization, custom
domain exceptions, and unit tests for key behavior.
