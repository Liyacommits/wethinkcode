# Instructor Key — DO NOT DISTRIBUTE TO TRAINEES

This file documents every bug intentionally injected into the codebase and every
stub feature left unimplemented, plus the expected test results. Keep this out
of whatever zip/repo you hand to trainees.

## Baseline expected test results

| Test class | Total | Expected pass | Expected fail |
|---|---|---|---|
| PersonTest | 6 | 6 | 0 |
| MemberTest | 23 | 19 | 4 |
| StaffTest | 26 | 20 | 6 |
| GymManagerTest | 21 | 17 | 4 |
| **Total** | **76** | **62** | **14** |

## Injected bugs (production code, currently causes real test failures)

1. **`Trainer.monthlySalary()`** — off-by-one: uses `(yearsOfService() + 1)` instead of `yearsOfService()`.
   - Fix: `return BASE_SALARY + (yearsOfService() * SALARY_PER_YEAR);`
   - Breaks: `trainerMonthlySalaryIncludesYearsOfServiceBonus`, `trainerMonthlySalaryUpdatesWithYearsOfService`

2. **`Receptionist.monthlySalary()`** — copy-paste bug: adds a per-year bonus (`yearsOfService() * 50.0`) despite the spec stating salary is fixed.
   - Fix: `return MONTHLY_SALARY;`
   - Breaks: `receptionistMonthlySalaryIsFixed`, `receptionistMonthlySalaryDoesNotChangeWithYearsOfService`

3. **`Member.makeActive(boolean status)`** — inverted logic: sets `this.active = !status` instead of `this.active = status`.
   - Fix: `this.active = status;`
   - Breaks: `makeActiveUpdatesValue` (MemberTest), `activeMembersReturnsOnlyActiveMembers` (GymManagerTest), and contributes to failing `totalMonthlyMemberRevenueExcludesInactiveMembers`

4. **`Staff.updateYearsOfService(int)`** — missing validation: the `IllegalArgumentException` guard for negative values was removed (note `setYearsOfService` still has it — inconsistent duplicate methods, itself a code smell worth flagging).
   - Fix: re-add `if (yearsOfService < 0) throw new IllegalArgumentException("Can't be negative");`
   - Breaks: `updateYearsOfServiceThrowsForNegativeValue`

5. **`GymManager.totalMonthlyMemberRevenue()`** — filter bug: sums fees for *all* members instead of only active ones.
   - Fix: re-add the `if (mem.isActive())` guard.
   - Breaks: `totalMonthlyMemberRevenueExcludesInactiveMembers`

## Latent bug — passes today, but is a landmine (not currently failing any test)

6. **`GymManager.gymName()`** — compares `String`s with `==` instead of `.equals()`:
   ```java
   if (gymName == "WeThinkCode Fitness") { return "WeThinkFitness"; }
   ```
   This passes only because both the field's value and the literal are compile-time
   constants and get interned to the same object in the JVM's string pool. Any
   caller that builds the gym name dynamically (e.g. from user input, config, or
   string concatenation at runtime) would silently break this. Left in deliberately
   as a discussion point for Question 6 (Brownfields) — a green suite doesn't mean
   bug-free code, it means *tested* behaviour is correct. Also worth flagging as a
   code smell: `gymName()` returning a *different* value than what was passed to the
   constructor is a surprising, undocumented side effect regardless of the `==` bug.

## Pre-existing code smells worth a mention (not bugs, no fix required)

- Duplicate/redundant API across the hierarchy: `role()` vs `getRole()`,
  `accessLevel()` vs `getAccessLevel()`, `fullName()` vs `getFullName()`, and
  `updateYearsOfService()` vs `setYearsOfService()` on `Staff`. Two naming
  conventions (fluent `x()` and JavaBean `getX()`) coexist for no clear reason —
  a nice trigger for a refactoring/code-review discussion if you want to extend
  this exercise.

## New stub features (compile-safe, deliberately wrong placeholders)

1. **`PremiumMember.discountedFee(int monthsAsMember)`** — stub returns `0.0`.
   - Correct implementation:
     ```java
     public double discountedFee(int monthsAsMember){
         return monthsAsMember >= 12 ? MONTHLY_FEE * 0.9 : MONTHLY_FEE;
     }
     ```
   - Currently failing: `discountedFeeIsFullPriceForNewMember`,
     `discountedFeeApplies10PercentDiscountAfterTwelveMonths`,
     `discountedFeeApplies10PercentDiscountForLongTenure`

2. **`Staff.isEligibleForBonus()`** (abstract) → `Trainer`/`Receptionist` stubs both return `false`.
   - `Receptionist`'s stub happens to already be correct (never eligible) — its test passes as-is.
   - `Trainer` correct implementation:
     ```java
     @Override
     public boolean isEligibleForBonus(){
         return yearsOfService() >= 5;
     }
     ```
   - Currently failing: `trainerWithFiveOrMoreYearsIsEligibleForBonus`

3. **`GymManager.mostSeniorStaff()`** — stub returns `null` unconditionally.
   - Correct implementation:
     ```java
     public Staff mostSeniorStaff(){
         Staff senior = null;
         for (Staff s : staffList){
             if (senior == null || s.yearsOfService() > senior.yearsOfService()){
                 senior = s;
             }
         }
         return senior;
     }
     ```
   - Currently failing: `mostSeniorStaffReturnsStaffWithHighestYearsOfService`,
     `mostSeniorStaffUpdatesWhenSeniorityChanges`
     (`mostSeniorStaffReturnsNullWhenNoStaff` already passes against the stub)

## Note on tooling

This environment had no `mvn`/`javac` available, so the expected pass/fail table
above was derived by manual trace-through of each test against the modified
source, not by an actual `mvn test` run. Run the suite yourself once before
distributing to confirm the counts, especially if you tweak any of the injected
bugs further.
