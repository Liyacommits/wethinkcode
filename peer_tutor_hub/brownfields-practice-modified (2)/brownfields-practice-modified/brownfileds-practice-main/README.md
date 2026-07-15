# 🏋️ Gym Membership System — Brownfields Assessment

## Overview

This assessment uses a gym membership system written in Java as the vehicle for testing five topics from the programme:

| Topic | Where it shows up in this assessment |
|---|---|
| **OOP** | The `Person` → `Member`/`Staff` → concrete-type class hierarchy already in the codebase |
| **Testing** | An existing JUnit suite you must read, interpret, and get back to green |
| **Brownfields** | The codebase is **not a blank skeleton** — it's already "shipped" code, warts and all |
| **Agile Methodology** | New features are specified the way a backlog/user-story would describe them |
| **Systems Design** | `GymManager` as a service layer, and the comprehension questions on architecture |

Unlike a typical greenfield exercise, **this codebase already compiles and most of it already works.** That's the point: real-world engineers spend far more time reading, debugging, and extending existing (brownfield) code than writing something from a blank file. Somewhere in `model/` and `service/` a previous developer introduced a handful of bugs — some obvious, some subtle — and left a few new features half-built. Your job is to find them using the test suite as your primary diagnostic tool, not to rewrite the system from scratch.

## Assessment Structure

This assessment has two components. You may complete them in any order.

| Component | Weight | Recommended Time |
|---|---|---|
| Brownfields Debugging & New Feature Implementation | **50%** | 2 hours |
| Comprehensive Long Questions | **50%** | 1 hour |

### Scoring

```
Coding Score  = (tests passed / total tests) × 50%
Long Q Score  = (marks earned / total marks) × 50%

Final Score   = Coding Score + Long Q Score
```

---

## ⚠️ Ground Rules

1. **Do NOT modify any file under `src/test/` or `Main.java`.** The tests are the specification — treat them the way you would treat acceptance criteria on a ticket. If a test looks "wrong" to you, that's worth a comment in your PR/answer, not a silent edit.
2. **Run the suite first, before you change anything.** `mvn test` is your map of the codebase's current health. Read every failure message before touching code — it tells you which class, which method, and (via the assertion message) which behaviour is broken.
3. **Fix the smallest thing that makes the test pass, for the right reason.** Don't hardcode a return value to satisfy an assertion — that's the brownfields equivalent of pushing a broken build to `main` on a Friday.
4. **One bug or one feature at a time.** Re-run `mvn test` after each fix so you always know your delta. This is the same discipline as small, reviewable commits in an agile team.


---

## Class Hierarchy

```
Person  (abstract)
├── Member  (abstract)
│   ├── BasicMember
│   ├── PremiumMember
│   └── StudentMember
└── Staff  (abstract)
    ├── Trainer
    └── Receptionist
```

---

## Project Structure

```
we-gym/
  pom.xml
  src/
    main/java/za/co/wethinkcode/
      Main.java                            
      model/
        Person.java                       
        Member.java                   
        BasicMember.java                  
        PremiumMember.java                  
        StudentMember.java                  
        Staff.java                          
        Trainer.java                        
        Receptionist.java                   
      service/
        GymManager.java                     
    test/java/za/co/wethinkcode/
      PersonTest.java
      MemberTest.java
      StaffTest.java
      GymManagerTest.java
```

> **Do NOT modify any test files or `Main.java`.** All your work goes in `model` and `service`.

Every file listed above already has an implementation — this is **not** a fill-in-the-`TODO` skeleton. Some methods are correct, some are subtly wrong, and three brand-new methods exist only as stubs (marked `NEW FEATURE - TDD` in comments). The `TODO` comments left over from an earlier version of this repo are mostly historical noise now — don't assume every `TODO` marks a real gap, and don't assume the absence of one means a method is correct.

---

## Getting Started

```bash
mvn compile
```

Run the full test suite to get your starting baseline — expect it to be mostly green with a handful of red:

```bash
mvn test
```

For a tighter debugging loop while you work on one class, scope the run:

```bash
mvn test -Dtest=StaffTest
```

---

## Debugging Approach (Brownfields Workflow)

Rather than re-implementing classes from scratch, work the way you would on a real legacy codebase:

1. Run `mvn test` and read the **failure list**, not just the pass/fail count.
2. For each failure, read the assertion message — it tells you the expected vs. actual value/behaviour.
3. Trace the failing method back to its class. Read the method fully before changing anything; brownfields bugs are often one wrong operator, one flipped boolean, or one copy-pasted line, not a fundamentally wrong design.
4. Fix the method, re-run only that test class, then re-run the full suite to check for regressions.
5. For the three stub methods (search the codebase for `NEW FEATURE - TDD`), read the accompanying tests as your specification and implement the method to satisfy them — this is the TDD "red → green" cycle in miniature.

> **Note:** not every problem in this codebase shows up as a failing test. `GymManager.gymName()` currently passes its test but contains a landmine (comparing `String`s with `==`). It's left as-is deliberately — a reminder that a green test suite tells you your *tested* behaviour is correct, not that your code is free of bugs. Worth a mention in Question 6.

## Implementation Steps (Reference)

The steps below describe the **intended/target** behaviour of each class — useful as a specification to check your fixes against, even though the classes are already implemented.

---

### Step 1 — Implement `Person` (Abstract)

**File:** `src/main/java/za/co/wethinkcode/model/Person.java`

`Person` is the root of the entire hierarchy. Every person in the system — whether a member or a staff member — is a `Person`.

#### Fields

| Field         | Type     | Details                   |
|---------------|----------|---------------------------|
| `firstName`   | `String` | Private and **immutable** |
| `lastName`    | `String` | Private and **immutable** |
| `email`       | `String` | Private                   |
| `phoneNumber` | `String` | Private                   |

#### Constructor

Accepts `firstName`, `lastName`, `email`, `phoneNumber`.

#### Methods

| Method                                         | Details                                                             |
|------------------------------------------------|---------------------------------------------------------------------|
| `firstName()`                                  | Returns first name.                                                 |
| `lastName()`                                   | Returns last name.                                                  |
| `email()` <br/> `addEmail(String)`             | Getter and setter.                                                  |
| `phoneNumber()` <br/> `addPhoneNumber(String)` | Getter and setter.                                                  |
| `fullName()`                                   | Returns `firstName + " " + lastName`.                               |
| `toString()`                                   | Returns a summary including full name and email.                    |
| `role()`                                       | **Abstract.** Every subclass must provide its own role description. |

---

### Step 2 — Implement `Member` (Abstract)

**File:** `src/main/java/za/co/wethinkcode/model/Member.java`

`Member` extends `Person` and adds membership-specific state. It stays abstract because the fee and access level vary by membership type.

#### Additional Fields

| Field      | Type      | Details                      |
|------------|-----------|------------------------------|
| `memberId` | `String`  | Private and **immutable**.   |
| `active`   | `boolean` | Private; defaults to `true`. |

#### Constructor

Accepts `firstName`, `lastName`, `email`, `phoneNumber`, `memberId`. Calls `super()`. Sets `active` to `true`.

#### Methods

| Method                                   | Details                                                                     |
|------------------------------------------|-----------------------------------------------------------------------------|
| `memberId()`                             | Returns member ID. No setter.                                               |
| `isActive()` <br/> `makeActive(boolean)` | Getter and setter.                                                          |
| `toString()`                             | Extends parent summary with `memberId` and active status.                   |
| `monthlyFee()`                           | **Abstract.** Returns the monthly fee in Rands.                             |
| `accessLevel()`                          | **Abstract.** Returns a description of gym areas accessible to this member. |

---

### Step 3 — Implement `BasicMember`, `PremiumMember`, `StudentMember`

All three extend `Member` and implement every abstract method.

> In all three: use the `@Override` annotation on every overridden method.

---

#### `BasicMember`

|                 | Details                                           |
|-----------------|---------------------------------------------------|
| Extends         | `Member`                                          |
| Extra fields    | None                                              |
| `MONTHLY_FEE`   | `public static final double MONTHLY_FEE = 299.00` |
| `monthlyFee()`  | Returns `MONTHLY_FEE`                             |
| `accessLevel()` | Returns `"Gym floor and cardio area only"`        |
| `role()`        | Returns `"Basic Member"`                          |
| `toString()`    | Includes `"Basic Member"` and parent summary      |

---

#### `PremiumMember`

|                 | Details                                                                                |
|-----------------|----------------------------------------------------------------------------------------|
| Extends         | `Member`                                                                               |
| Extra field     | `personalTrainerAssigned (boolean)` — private, defaults to `false`. Getter and setter. |
| `MONTHLY_FEE`   | `public static final double MONTHLY_FEE = 699.00`                                      |
| `monthlyFee()`  | Returns `MONTHLY_FEE`                                                                  |
| `accessLevel()` | Returns `"Full access: gym floor, cardio, classes, and pool"`                          |
| `role()`        | Returns `"Premium Member"`                                                             |
| `toString()`    | Includes `"Premium Member"` and whether a trainer is assigned                          |

---

#### `StudentMember`

|                 | Details                                                                       |
|-----------------|-------------------------------------------------------------------------------|
| Extends         | `Member`                                                                      |
| Extra field     | `studentNumber (String)` — private and **immutable**. Getter only, no setter. |
| Constructor     | Accepts all `Member` params plus `studentNumber`                              |
| `MONTHLY_FEE`   | `public static final double MONTHLY_FEE = 149.00`                             |
| `monthlyFee()`  | Returns `MONTHLY_FEE`                                                         |
| `accessLevel()` | Returns `"Gym floor only"`                                                    |
| `role()`        | Returns `"Student Member"`                                                    |
| `toString()`    | Includes `"Student Member"` and the student number                            |

> **Design Hint - Polymorphism:** Because `BasicMember`, `PremiumMember`, and `StudentMember` all extend `Member`, you can store any of them in a `Member` variable and call `getMonthlyFee()` or `getAccessLevel()`. Java will automatically call the right version at runtime. This is polymorphism in action.

---

### Step 4 — Implement `Staff` (Abstract)

**File:** `src/main/java/za/co/wethinkcode/model/Staff.java`

`Staff` extends `Person` and adds employment-specific state. Like `Member`, it stays abstract because salary and duties differ per role.

#### Additional Fields

| Field            | Type     | Details                    |
|------------------|----------|----------------------------|
| `employeeId`     | `String` | Private and **immutable**. |
| `yearsOfService` | `int`    | Private                    |

#### Constructor

Accepts `firstName`, `lastName`, `email`, `phoneNumber`, `employeeId`, `yearsOfService`. Calls `super()`.

#### Methods

| Method                                              | Details                                                                           |
|-----------------------------------------------------|-----------------------------------------------------------------------------------|
| `employeeId()`                                      | Returns employee ID. No setter.                                                   |
| `yearsOfSevice()` <br/> `updateYearsOfService(int)` | Getter and Setter. Setter throws `IllegalArgumentException` if value is negative. |
| `toString()`                                        | Extends parent summary with `employeeId` and `yearsOfService`.                    |
| `monthlySalary()`                                   | **Abstract.** Returns monthly gross salary.                                       |
| `duties()`                                          | **Abstract.** Returns a description of key responsibilities.                      |

---

### Step 5 — Implement `Trainer` and `Receptionist`

Both extend `Staff` and implement every abstract method.

---

#### `Trainer`

|                   | Details                                                                        |
|-------------------|--------------------------------------------------------------------------------|
| Extends           | `Staff`                                                                        |
| Extra fields      | `specialisation (String)` — mutable. `certification (String)` — **immutable**. |
| `BASE_SALARY`     | `public static final double BASE_SALARY = 18_000.00`                           |
| `SALARY_PER_YEAR` | `public static final double SALARY_PER_YEAR = 500.00`                          |
| `monthlySalary()` | Returns `BASE_SALARY + (yearsOfService × SALARY_PER_YEAR)`                     |
| `duties()`        | Returns `"Personal training sessions and fitness assessments"`                 |
| `role()`          | Returns `"Trainer (" + specialisation + ")"`                                   |
| `toString()`      | Includes specialisation and certification                                      |

---

#### `Receptionist`

|                   | Details                                                                 |
|-------------------|-------------------------------------------------------------------------|
| Extends           | `Staff`                                                                 |
| Extra field       | `shift (String)` - `"Morning"`, `"Afternoon"`, or `"Evening"`. Mutable. |
| `MONTHLY_SALARY`  | `public static final double MONTHLY_SALARY = 12_000.00`                 |
| `monthlySalary()` | Returns `MONTHLY_SALARY` - fixed, regardless of years of service        |
| `duties()`        | Returns `"Member check-in, phone enquiries, and administrative tasks"`  |
| `role()`          | Returns `"Receptionist (" + shift + " shift)"`                          |
| `toString()`      | Includes shift information                                              |

---

### Step 6 — Implement `GymManager`

**File:** `src/main/java/za/co/wethinkcode/service/GymManager.java`

`GymManager` ties the system together. The reporting methods here are where **polymorphism is most visible** — they work with `Member` and `Staff` references, calling overridden methods without knowing the concrete type.

#### Fields

| Field       | Type           | Details                          |
|-------------|----------------|----------------------------------|
| `gymName`   | `String`       | Private and immutable.           |
| `members`   | `List<Member>` | Private. All registered members. |
| `staffList` | `List<Staff>`  | Private. All employed staff.     |

#### Constructor

Accepts `gymName`. Initialises both lists as empty `ArrayList`s.

#### Methods

| Method                          | Details                                                                                |
|---------------------------------|----------------------------------------------------------------------------------------|
| `addMember(Member)`             | Adds a member to the list.                                                             |
| `removeMember(String memberId)` | Removes by ID. Throws `IllegalArgumentException` if not found.                         |
| `findMember(String memberId)`   | Returns the `Member` or `null` if not found.                                           |
| `members()`                     | Returns `Collections.unmodifiableList(members)`.                                       |
| `activeMembers()`               | Returns a **new** list of members where `isActive()` is `true`.                        |
| `addStaff(Staff)`               | Adds a staff member.                                                                   |
| `findStaff(String employeeId)`  | Returns the `Staff` or `null` if not found.                                            |
| `staffList()`                   | Returns `Collections.unmodifiableList(staffList)`.                                     |
| `totalMonthlyMemberRevenue()`   | Sums `getMonthlyFee()` for all **active** members. Returns `0.0` if none.              |
| `totalMonthlyStaffCost()`       | Sums `getMonthlySalary()` for all staff. Returns `0.0` if none.                        |
| `printAllRoles()`               | Calls `getRole()` on every `Person` (members + staff) and prints each to `System.out`. |
| `gymName()`                     | Returns the gym name.                                                                  |

---

### Step 7 — New Features (TDD)

Three small features were specced by the tests but never finished by the previous developer. Each is a stub method that compiles but returns an obviously wrong placeholder value. Find them (search for `NEW FEATURE - TDD` in the source) and implement each one so its tests go green.

| Feature | Class | Method | Spec (read the tests for the exact contract) |
|---|---|---|---|
| Loyalty discount | `PremiumMember` | `discountedFee(int monthsAsMember)` | Members with 12+ months tenure get 10% off `MONTHLY_FEE`; otherwise they pay full price. |
| Bonus eligibility | `Staff` (abstract) → `Trainer`, `Receptionist` | `isEligibleForBonus()` | A `Trainer` is eligible once `yearsOfService` reaches 5. A `Receptionist` is never eligible. |
| Most senior staff | `GymManager` | `mostSeniorStaff()` | Returns the `Staff` with the highest `yearsOfService`; `null` if `staffList` is empty. |

This mirrors how a feature would actually arrive on an agile team: as a short spec/user-story plus a set of acceptance tests (already written for you), not as a fully-detailed algorithm.

---

## Comprehension Questions
 
Answer all eight questions in the `answers.txt` file provided in your repository. Write in full sentences. Where questions ask for code examples, keep them short and focused.
 
---
 
### Question 1 — Object-Oriented Programming **(10 marks)**
 
Your team lead is reviewing your code and asks you to walk them through the four core OOP principles — Encapsulation, Abstraction, Inheritance, and Polymorphism. For each principle, explain what it is, how you would identify it when reading through a codebase, and what it is used for.
 
 
---
 
### Question 2 — Problem Statements **(10 marks)**
 
You have just joined a development team and been handed a vague brief for a new feature. A senior developer tells you to write a problem statement before writing a single line of code. Explain what a problem statement is, what it should contain, and why it is important to define it clearly before development begins.
 
 
---
 
### Question 3 — Test-Driven Development **(10 marks)**
 
A junior developer on your team has never heard of TDD and asks you to explain it. Describe the process and the cycle that governs it, what happens at each stage, why tests are written before the implementation, and what effect this has on the quality and design of the code produced.
 
 
---
 
### Question 4 — The Super Constructor **(10 marks)**
 
A classmate is getting a compilation error they cannot explain — their subclass constructor is failing and they do not understand why. Explain what the super constructor is, why it exists, and how it is used. Use a short code example to support your explanation.
 
 
---
 
 
### Question 5 — Robot Worlds: Technical Reflection **(10 marks)**
 
You worked on a Greenfield project called Robot Worlds during this programme. Describe the project from a technical perspective. Your answer should address the key concepts and decisions that governed the system; such as the architecture, communication between components, how OOP principles were applied, and how correctness was ensured through testing.
 
Do not describe minor robot behaviours. Focus on the technical foundations that held the system together.

---

### Question 6 — Brownfields Development **(10 marks)**

Before you started debugging, this gym system already compiled and most of its tests already passed. Explain what a "brownfield" project is, how it differs from a "greenfield" project, and what specific challenges legacy/brownfield code introduces that greenfield code doesn't. Use at least one concrete example from a bug you found and fixed in this codebase to illustrate your answer.

---

### Question 7 — Agile Methodology **(10 marks)**

The three new features in Step 7 were each described to you as a short spec plus a set of pre-written acceptance tests, rather than a full design document. Explain what Agile methodology is, contrast it with a traditional Waterfall approach, and describe how concepts like user stories, sprints, and iterative delivery apply to the way those three features were presented to you.

---

### Question 8 — Systems Design **(10 marks)**

`GymManager` sits between `Main` and the `Member`/`Staff` hierarchy, and every external interaction with a member or staff record goes through it rather than touching the lists directly. Explain what this kind of layer is called, why a system is designed this way, and what would break (or become harder) if `Main.java` manipulated the `members` and `staffList` collections directly instead. Reference at least one general systems design principle (e.g. separation of concerns, encapsulation of collections, single point of control) in your answer.

---

*Keep the gains coming! 💪*