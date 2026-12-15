# Exercise Notes

## Exercise 1 — Visibility

The `Member` class contains:

- `- memberId: String` — `private`, accessible only inside `Member`.
- `# maxLoans: int` — `protected`, accessible inside `Member`, its subclasses, and classes in the same package.
- `+ getName(): String` — `public`, callable from any class.

## Exercise 2 — Inheritance

`Magazine` extends the abstract class `LibraryItem` and returns `14` from `getLoanDays()`. It does not implement `Lendable` because the exercise's design does not assign lending operations to `Magazine`; inheriting from `LibraryItem` alone is sufficient to provide the common item structure and loan-period method.

## Exercise 3 — Realization

`Reservable` declares `reserve(String memberId)`. `Book` implements this interface and provides the method. `Main` calls `book.reserve(member.getMemberId())`.

## Exercise 4 — Aggregation

`Library` stores members in a list, but each `Member` is created outside the library and passed to `addMember`. The demonstration keeps an independent reference to a member, sets the library reference to `null`, and then reads the member's name. The member remains usable because the independent reference still points to it.

## Exercise 5 — Composition

`Catalog` declares a private final `Shelf` and creates it inside its constructor. There is no setter or getter for the shelf, so outside code cannot inject or obtain that component through the public API. This models strong ownership. In Java, object reclamation is handled by garbage collection; composition expresses the ownership/lifecycle design rather than manually destroying an object.

## Exercise 6 — Reverse Engineering

The `Course` class reproduces the supplied code. Its `teacher` attribute is private and final, and the constructor creates the `Teacher` internally, so the intended UML relationship is composition. The `students` attribute is a private list of `Student` references; following the lab answer-key hint, the intended relationship is aggregation, with multiplicity `0..*` at the `Student` end. The supplied snippet does not show a method that inserts students, so the aggregation interpretation follows the lab's stated hint about students being supplied externally.

The UML diagram is provided as `diagrams/Exercise6_Course_UML.svg`.
