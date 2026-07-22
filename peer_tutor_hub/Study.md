# Study Guide: Testing, Brownfield, Agile, OOP, Systems Design (Java Edition)

These five topics aren't really one family of concepts — they sit at different layers of software work. Here's the map before we zoom in:

| Topic | Layer | Question it answers |
|---|---|---|
| OOP | **Code** | How do I structure classes and objects? |
| Testing | **Code → Verification** | How do I know my code works? |
| Systems Design | **Architecture** | How do components talk to each other at scale? |
| Agile | **Process** | How does a team plan and deliver work? |
| Brownfield | **Project context** | Am I building fresh or working inside something old? |

Each section below compares the concept to its "opposite number" so the differences stick.

---

## 1. OOP (Object-Oriented Programming) — compared to Procedural & Functional

### Core concepts (the 4 pillars)
- **Encapsulation** — bundle data + behavior, hide internals with `private`, expose via getters/methods.
- **Abstraction** — expose *what* something does, hide *how* (interfaces, abstract classes).
- **Inheritance** — a class reuses/extends another (`extends`).
- **Polymorphism** — one interface, many implementations (method overriding/overloading).

### Java example
```java
abstract class Animal {
    protected String name;
    Animal(String name) { this.name = name; }
    abstract String makeSound(); // abstraction
}

class Dog extends Animal { // inheritance
    Dog(String name) { super(name); }
    @Override
    String makeSound() { return name + " says Woof"; } // polymorphism
}

class Cat extends Animal {
    Cat(String name) { super(name); }
    @Override
    String makeSound() { return name + " says Meow"; }
}

public class Main {
    public static void main(String[] args) {
        List<Animal> animals = List.of(new Dog("Rex"), new Cat("Whiskers"));
        for (Animal a : animals) System.out.println(a.makeSound()); // polymorphic call
    }
}
```

### Compared to Procedural Programming (e.g., C)
| | OOP | Procedural |
|---|---|---|
| Unit of organization | Objects (data + behavior together) | Functions operating on separate data |
| State | Encapsulated inside objects | Usually global/passed around explicitly |
| Reuse | Inheritance, composition | Function libraries |
| Good for | Large, evolving codebases, modeling real-world entities | Simple scripts, performance-critical/embedded code |

### Compared to Functional Programming (e.g., Java Streams/Lambdas)
| | OOP | Functional |
|---|---|---|
| Core unit | Objects with mutable state | Pure functions, immutable data |
| Side effects | Common (setters mutate state) | Avoided/minimized |
| Java flavor | Classes, interfaces | `Stream`, `Optional`, lambdas, `Function<T,R>` |

Java is multi-paradigm — you'll use OOP for structure and functional style for data pipelines:
```java
List<String> names = animals.stream()
    .map(Animal::makeSound)   // functional
    .filter(s -> s.contains("Woof"))
    .collect(Collectors.toList());
```

**Which is "better"?** Not a real ranking — it's fit-for-purpose:
- OOP wins for large systems that model real entities and need extensibility (banking systems, enterprise apps).
- Functional wins for data transformation pipelines, concurrency safety (immutability avoids race conditions).
- Procedural wins for tiny scripts or systems programming where OOP's overhead isn't worth it.
- In practice, modern Java code blends OOP structure with functional-style stream operations — that combo is usually the strongest default.

---

## 2. Testing — compared to Debugging, and Manual vs Automated

### The testing pyramid (bottom = most tests, fastest, cheapest)
1. **Unit tests** — test one method/class in isolation. Java tool: **JUnit 5**, mocking with **Mockito**.
2. **Integration tests** — test multiple components together (e.g., service + database).
3. **End-to-end (E2E) tests** — test the whole system like a user would (e.g., Selenium, REST Assured).

### Java example (JUnit 5)
```java
class CalculatorTest {
    Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void throwsOnDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }
}
```

### Testing vs Debugging
| | Testing | Debugging |
|---|---|---|
| Purpose | Proactively verify correctness | Reactively find the cause of a known bug |
| When | Before/during development, continuously | After something breaks |
| Tools (Java) | JUnit, Mockito, TestNG | Debugger (breakpoints in IntelliJ/Eclipse), logs |

### Manual vs Automated Testing
| | Manual | Automated |
|---|---|---|
| Speed | Slow, human-driven | Fast, repeatable, runs in CI/CD |
| Cost over time | Increases (repetitive) | Upfront cost, cheap to re-run |
| Best for | Exploratory testing, UX checks | Regression testing, unit/integration checks |

### TDD (Test-Driven Development) vs writing tests after
- **TDD**: Red (write failing test) → Green (write minimal code to pass) → Refactor.
- **Test-after**: write code first, add tests later (or never — "test debt").

**Which is better?**
- Automated unit tests are almost always worth it — cheap to run, catch regressions.
- TDD is great for well-understood logic (algorithms, business rules) but can slow you down when requirements are still shifting.
- A healthy real-world mix: lots of unit tests, some integration tests, few E2E tests (the pyramid shape) — because E2E tests are slow and brittle if overused.

---

## 3. Brownfield vs Greenfield Projects

- **Greenfield**: starting from scratch, empty repo, you choose the stack, architecture, conventions.
- **Brownfield**: working inside an *existing* codebase — legacy code, existing architecture, existing tech debt, real users depending on it already.

| | Greenfield | Brownfield |
|---|---|---|
| Freedom | High — pick your own libraries, structure | Constrained — must fit existing patterns |
| Risk | Unknowns about scale/requirements | Regression risk — breaking existing behavior |
| Speed early on | Fast (no baggage) | Slower (need to understand existing system first) |
| Key skill | Architecture design | Reading code, refactoring safely, writing characterization tests |
| Typical Java tasks | Setting up Spring Boot project from zero | Upgrading a Java 8 monolith, adding tests to untested legacy code |

**Why this connects to Testing & OOP:** Brownfield work is where testing earns its keep — you often can't safely refactor legacy Java code without first writing tests around the *current* behavior (sometimes called "characterization tests"), then improving the design (often using OOP principles like extracting interfaces to decouple tightly-coupled legacy classes).

**Which is better?** Neither — they're not competing, they're contexts you're placed in. Most professional Java developers spend far more time in brownfield work than greenfield, since most software already exists and needs maintaining. Greenfield is exciting but rarer; brownfield skills (reading unfamiliar code, safe refactoring, regression testing) are what most jobs actually demand day-to-day.

---

## 4. Agile Methodology — compared to Waterfall

### Core Agile concepts
- **Iterative delivery**: work in short cycles (**sprints**, typically 1–2 weeks) instead of one long plan.
- **Frameworks**: **Scrum** (sprints, daily standups, sprint review/retro, backlog) and **Kanban** (continuous flow, visual board, WIP limits).
- **Artifacts**: user stories ("As a user, I want to log in so that I can access my account"), backlog, burndown chart.
- **Roles (Scrum)**: Product Owner, Scrum Master, Development Team.

### Agile vs Waterfall
| | Agile | Waterfall |
|---|---|---|
| Structure | Iterative, incremental | Sequential phases (requirements → design → build → test → deploy) |
| Change | Embraces changing requirements | Change is costly, discouraged mid-project |
| Feedback | Continuous (every sprint) | Mostly at the end |
| Documentation | Lighter, "working software over documentation" | Heavy upfront documentation |
| Best for | Products with evolving/unclear requirements (most modern software) | Projects with fixed, well-understood requirements (e.g., regulated hardware/firmware builds) |

### How this shows up for a Java dev day-to-day
- Tickets in Jira representing user stories.
- Sprint planning → you pick up a ticket like "Implement password reset endpoint."
- Daily standup: quick status update.
- Code review + CI pipeline (JUnit tests run automatically) before merge.
- Sprint review: demo the feature; retro: what went well/poorly.

**Which is better?** For most software (especially anything user-facing, like web apps), Agile wins because requirements evolve as users give feedback. Waterfall still makes sense for projects where requirements are truly fixed and changes are extremely expensive (e.g., safety-critical embedded systems, aerospace). Agile isn't "faster" by definition — it's better at *adapting*.

---

## 5. Systems Design — compared to "just writing code" / low-level design

Systems design (a.k.a. "high-level design" or HLD) is about how big components fit together — separate from OOP, which is "low-level design" (LLD, how classes within one component fit together).

### Core concepts
- **Scalability**: vertical (bigger machine) vs horizontal (more machines).
- **Load balancing**: distribute requests across servers.
- **Caching**: Redis/Memcached to avoid recomputing/re-fetching.
- **Databases**: SQL (strong consistency, relations) vs NoSQL (scale, flexible schema).
- **Microservices vs Monolith**: many small independently-deployable services vs one large deployable unit.
- **Message queues**: Kafka/RabbitMQ for async communication between services.
- **CAP theorem**: in a distributed system, you can only fully guarantee 2 of Consistency, Availability, Partition tolerance.

### Systems Design vs OOP Design (High-Level vs Low-Level)
| | Systems Design (HLD) | OOP Design (LLD) |
|---|---|---|
| Scope | Whole system: services, databases, network | Inside one service: classes, interfaces |
| Example decision | "Should this be a microservice or part of the monolith?" | "Should `PaymentProcessor` be an interface with multiple implementations?" |
| Java tools involved | Spring Boot, Kafka clients, Docker/Kubernetes | Just core Java — classes, interfaces, design patterns |
| Failure mode if done badly | System can't scale, outages, bottlenecks | Code becomes hard to maintain/extend, but system still "runs" |

### Monolith vs Microservices (a common systems design decision)
| | Monolith | Microservices |
|---|---|---|
| Deployment | One unit | Independent services |
| Simplicity early on | Simpler to build/debug | More operational complexity (networking, service discovery) |
| Scaling | Scale the whole app | Scale only the services that need it |
| Team size fit | Small teams | Larger orgs, many teams working independently |

**Which is better?** Start with a **monolith** for new products (most startups) — it's simpler and faster to iterate. Move to microservices only once you actually hit organizational or scaling pain (Amazon and Netflix didn't start as microservices — they grew into it). "Microservices by default" is a common over-engineering trap.

---

## How they all connect (the big picture)

1. You use **OOP** to write clean, extensible classes.
2. You write **tests** to verify those classes behave correctly, and to make future changes safe.
3. Your team delivers this work using an **Agile** process (sprints, backlogs, standups).
4. Often you're not starting fresh — you're working in a **brownfield** codebase, where testing and careful OOP refactoring matter even more.
5. Zooming out from any single class, **systems design** determines how all these services/components fit together at scale.

A good mental model: **OOP = how you write one Lego brick. Systems Design = how you arrange many Lego sets into a city. Testing = how you make sure bricks don't fall apart. Agile = how the Lego-building team organizes their work. Brownfield = building additions onto a city someone already built**, versus greenfield's empty lot.

---

## Quick self-check questions (test yourself)
1. Why might you choose composition over inheritance in Java? (Hint: avoids fragile base class problem.)
2. What's the difference between a unit test and an integration test for a Java REST endpoint?
3. Why is TDD sometimes *harder* to apply in brownfield codebases with no existing tests?
4. In Scrum, what's the difference between a sprint review and a sprint retrospective?
5. Why might a company choose a monolith even in 2026, despite microservices being popular?
