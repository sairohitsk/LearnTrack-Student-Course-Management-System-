# Design Notes

## Why ArrayList Instead of Array?

Arrays in Java have a fixed size — you must declare the size upfront and it cannot change. In a student management system, we don't know how many students or courses will be added at runtime.

`ArrayList` solves this cleanly:
- It resizes automatically as elements are added or removed.
- It provides convenient methods like `add()`, `remove()`, and iteration via enhanced for-loops.
- It works seamlessly with generics (e.g., `ArrayList<Student>`), giving us compile-time type safety.

The trade-off is a small memory overhead from object boxing, but that is irrelevant at the scale of this application.

---

## Where Static Members Were Used and Why

**`IdGenerator` utility class** — The ID counters (`studentIdCounter`, `courseIdCounter`, etc.) are `static` because they must be shared across the entire application. If they were instance variables, each service instance would start counting from 1 again, causing ID collisions. Static fields belong to the class itself, not to any instance, making them the correct tool for shared global counters.

The `IdGenerator` class itself has a `private` constructor and only `static` methods. This is the standard Java idiom for a utility class: there's no meaningful reason to instantiate it, so we prevent it.

**`Main.java`** — The `Scanner`, `StudentService`, `CourseService`, and `EnrollmentService` are declared `static` in `Main` because the `main()` method is static. All the menu-handling helper methods (`handleStudentMenu`, `addStudent`, etc.) are also `static` for the same reason — they are called from a static context without creating a `Main` object.

---

## Where Inheritance Was Used and What We Gained

`Person` is a base class holding the fields (`id`, `firstName`, `lastName`, `email`) and a `getDisplayName()` method that all people share. `Student` and `Trainer` both `extend Person`.

Benefits realised:
1. **Code reuse** — we don't duplicate the four shared fields in both `Student` and `Trainer`.
2. **Polymorphism** — `getDisplayName()` is overridden in both subclasses to return a richer string (a `Student` shows the batch, a `Trainer` shows their expertise). Calling `person.getDisplayName()` always gives the right representation for the actual runtime type.
3. **Extensibility** — if we later add `Admin extends Person`, the shared fields and `getDisplayName` contract come for free.

`super(id, firstName, lastName, email)` is used in both `Student` and `Trainer` constructors to avoid redundantly setting the same fields again.

---

## Separation of Concerns

| Layer     | Package    | Responsibility                                      |
|-----------|------------|-----------------------------------------------------|
| Entity    | `entity`   | Plain data objects — no logic beyond getters/setters|
| Service   | `service`  | Business rules, validation, in-memory storage       |
| UI        | `ui`       | Reading input, printing output, calling services    |
| Exception | `exception`| Custom checked exceptions for domain errors         |
| Util      | `util`     | Stateless helpers (ID generation, input validation) |
