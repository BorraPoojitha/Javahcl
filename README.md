# HCL Java Training

This repository contains a 14-day Java training sequence, a student registration practical, and a food delivery database script. The day folders contain standalone examples named `Main.java`.

## 14-day course plan

| Day | Topics and example |
| --- | --- |
| [Day 1](./day1/) | Functional interfaces with `Predicate` and `Consumer` |
| [Day 2](./day2/) | Lambda expressions and custom functional interfaces |
| [Day 3](./day3/) | Streams: filtering, sorting, grouping, and numeric summaries |
| [Day 4](./day4/) | `Optional` and null-safe values |
| [Day 5](./day5/) | Creating and coordinating threads |
| [Day 6](./day6/) | `ExecutorService`, `Callable`, and `Future` |
| [Day 7](./day7/) | `CompletableFuture` pipelines |
| [Day 8](./day8/) | Combining asynchronous results with `thenCombine` |
| [Day 9](./day9/) | Primitive types, casting, parsing, conditionals, switch, and loops |
| [Day 10](./day10/) | Classes, constructors, inheritance, polymorphism, and `Comparable` |
| [Day 11](./day11/) | Lists, sets, maps, queues, comparators, generics, and wildcards |
| [Day 12](./day12/) | Custom checked exceptions and try-with-resources |
| [Day 13](./day13/) | Modern Java: `var`, immutable factories, records, sealed types, switch expressions, and pattern matching |
| [Day 14](./day14/) | Enrollment checkpoint using classes, validation, collections, and streams |

The examples cover selected topics from the roadmap. The separate `CoreJavaExamples.java` and `ModernJavaExamples.java` files provide additional examples. Day 13 and `ModernJavaExamples.java` require JDK 17 or later; JDK 17 is recommended for the full set.

## Repository contents

- Student registration practical in `StudentRegistration.java`.
- [terminal.png](./terminal.png) — sample output for the student registration practical.
- [14-12-2026/](./14-12-2026/) — an additional dated Java exercise.
- [food_del_db.sql](./food_del_db.sql) — food delivery database schema and sample data.

## Run a day

From the repository directory, change to the day folder and compile its class. For example:

```sh
cd day9
javac Main.java
java Main
```

Repeat with `day1` through `day14`. Day 13 uses Java 17 language features.

## Run the roadmap examples

The core examples require JDK 9 or later:

```sh
javac CoreJavaExamples.java
java CoreJavaExamples
```

The modern examples require JDK 17 or later:

```sh
javac ModernJavaExamples.java
java ModernJavaExamples
```

## Run the student registration practical

Use JDK 11 or later from the repository directory:

```sh
javac StudentRegistration.java
java StudentRegistration
```

The program demonstrates `List.of()` and `Map.of()` for immutable collections, `isBlank()` and `strip()` for string validation, and `repeat()` and `lines()` for output formatting. Attempts to modify the list and map raise `UnsupportedOperationException`; each is caught separately so the program can report both results.

![Terminal output from the student registration practical](./terminal.png)

## Git practice

The course roadmap also includes Git fundamentals and branching. Practice `init`, `clone`, `add`, `commit`, `push`, `pull`, `.gitignore`, creating branches, merging, rebasing, and resolving a merge conflict in a disposable practice repository.
