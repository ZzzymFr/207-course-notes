# Design exercise solutions

## Chapter 3 — Reading and writing UML

**1. Account hierarchy.** The protected balance is accessible to both subclasses.
Each constructor passes its opening balance to the superclass. The declarations
below omit the operation bodies, as the question asks.

```java
abstract class Account {
    protected double balance;

    public Account(double balance) { this.balance = balance; }
    public void deposit(double amount) { /* ... */ }
    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) { super(balance); }
    public boolean withdraw(double amount) { /* ... */ }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) { super(balance); }
    public boolean withdraw(double amount) { /* ... */ }
    public void addInterest() { /* ... */ }
}
```

**2. Vehicle hierarchy.** A `Car` provides the first implementation of
`Vehicle.maxSpeed()`. An `ElectricCar` overrides that implementation, inherits
the protected `make` field and adds a private `batteryLevel`. Only
`ElectricCar` realizes `Chargeable`. The repository's completed diagram shows
the constructors, visibility and all three arrows. [Vehicle class diagram](../plantuml/uml-vehicles.puml)

## Chapter 8 — Specifying a library

**1. Nouns, responsibilities and relationships.** [Library class diagram](../plantuml/exercises/library-uml.puml)

| Noun or phrase | Design decision |
| --- | --- |
| Library, catalogue | The library looks up a member at login. Its catalogue looks up items and enforces unique catalogue numbers when adding them. |
| Item, title, catalogue number | An abstract item owns the two identifying attributes. Two copies of the same title can have different catalogue numbers. |
| Books, DVDs, three weeks, one week | A lending item stores its loan period in days. Books use 21 and DVDs use 7. Both calculate the due date by adding the period to the borrowing date. |
| Reference-only item | A reference item inherits the catalogue attributes. Only a lending item implements the borrowing and hold operations of the `Borrowable` interface. |
| Member, member number, librarian | A member has a number and requests holds. A librarian adds items through the catalogue and waives fees through the member. The specification gives these roles no shared fields or operations that require a person superclass. |
| Loan, hold | A loan records the borrower and due date. A hold records the requester. Each belongs to one lending item. |
| Late fee | A member has an outstanding balance that a librarian can clear. The specification does not require a separate fee history. |

**2. Placing a hold.**

1. The member supplies their number. `Library.login` finds the registered member
   or reports that the number is unknown.
2. The caller looks up the catalogue number with `Catalogue.find`. A missing
   item ends the request. A reference item cannot accept a hold.
3. For a lending item, `Member.placeHold(item)` calls `item.placeHold(this)`.
4. The lending item checks its current loan using `isOnLoan()`. If there is no
   loan, the request ends without creating a hold. Otherwise, the item creates
   a hold for the requesting member, adds it to its pending holds and returns it
   as confirmation. The eligibility check and insertion form one operation so a
   simultaneous return cannot invalidate the check.

The lending item knows its current loan, which makes an availability check
local to the object that accepts the hold. A loan register indexed by catalogue
number is another defensible owner. A register makes cross-item reports easier,
but every borrow, return and hold must consult the same register.

**3. Reserve a study room.**

- **Primary actor and goal.** A student wants to reserve a particular room for
  their group at the selected time.
- **Preconditions.** The student is signed in and has selected a room, date and
  time slot.
- **Trigger.** The student submits the reservation request.
- **Success outcome.** One reservation records the student's room and time slot.
  The student receives confirmation identifying that booking.

| Step | Main success scenario |
| --- | --- |
| 1 | The student submits the selected room, date and time. |
| 2 | The system checks for an overlapping booking and reserves the available slot for the student in one operation. |
| 3 | The system confirms the room, date and time to the student. |

- **2a — The room became unavailable.** The system reports the conflict and
  offers the student a chance to select another slot. It creates no reservation
  for this request.
- **2b — The selected time has passed before submission.** The system explains
  that the time is in the past and prompts for a future slot. The booking
  schedule stays as it was.
