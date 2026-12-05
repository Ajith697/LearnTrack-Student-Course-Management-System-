# Design Notes

## Why ArrayList instead of an array?
Arrays have a fixed size. We don't know how many students, courses or enrollments will be added. `ArrayList` grows automatically and gives `add`, `remove`, `isEmpty` and `size` out of the box, so there is no manual resizing or shifting of elements.

## Where static members are used and why
- `IdGenerator` holds `private static int` counters (`studentIdCounter`, `courseIdCounter`, ...) with static `getNextXxxId()` methods. IDs must be unique across the whole program, not per object, so the counters belong to the class. The constructor is private because the class is never instantiated.
- `InputValidator` has static helper methods (`parseInt`, `requireNonBlank`, `isValidEmail`). They keep no state, so no object is needed.
- `Main` uses static fields for its single `Scanner` and the services.

## Where inheritance is used and what it gives us
- `Person` is the base class (id, names, email, `getFullName()`, `getDisplayName()`). `Student` and `Trainer` extend it.
- Constructors call `super(...)` so shared fields are set in one place.
- `getDisplayName()` is overridden: `Student` appends the batch, `Trainer` prefixes "Trainer" and the expertise. Code holding a `Person` reference gets the right behaviour (polymorphism).
- Gain: no duplicated fields and getters, and a new person type is cheap to add.

## Other choices
- **Layers:** entity (data), service (rules), ui (input/output). `Main` never touches the lists directly.
- **Overloading:** `Student` has constructors with and without email. `StudentService.addStudent` has overloads with and without email.
- **Exceptions:** `EntityNotFoundException` for missing IDs, `InvalidInputException` for bad input and rule violations. `Main` catches them and prints a message.
- **Soft delete:** students are deactivated, not removed, so enrollment history stays intact.
- **Enrollment status** is an enum (`ACTIVE`, `COMPLETED`, `CANCELLED`) to avoid typos in strings.
