# Exercise Notes

## Exercise 1 — Visibility
- `- memberId: String` is `private`, accessible only inside `Member`.
- `# maxLoans: int` is `protected`, accessible inside `Member`, its subclasses, and classes in the same package.
- `+ getName(): String` is `public`, callable from any class.

## Exercise 2 — Inheritance
`Magazine` extends abstract `LibraryItem` and returns 14 from `getLoanDays()`. It does not implement `Lendable` because this exercise does not assign lending operations to `Magazine`.

## Exercise 3 — Realization
`Reservable` declares `reserve(String memberId)`. `Book` implements it, and `Main` calls `book.reserve(member.getMemberId())`.

## Exercise 4 — Aggregation
`Library` stores externally created `Member` objects. The demonstration retains an independent reference, removes the library reference, and shows the member is still usable.

## Exercise 5 — Composition
`Catalog` creates a private final `Shelf` in its constructor and exposes no setter or getter. This models strong ownership. Java uses garbage collection; composition expresses the ownership/lifecycle design.

## Exercise 6 — Reverse Engineering
`Course` creates its `Teacher` internally, so the intended relationship is composition. Its list of `Student` references is treated as aggregation, following the lab's answer-key hint; multiplicity at the Student end is `0..*`. The provided snippet does not show a method that inserts students, so this interpretation follows the manual's stated hint.
