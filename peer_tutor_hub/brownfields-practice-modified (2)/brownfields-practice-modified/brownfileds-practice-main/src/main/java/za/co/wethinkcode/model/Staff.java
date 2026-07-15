package za.co.wethinkcode.model;

public abstract class Staff extends Person {

    // TODO: declare private fields
    private final String employeeId;
    private int yearsOfService;

    // TODO: implement constructor (call super())
    public Staff(final String firstname, final String lastname, String email, String phoneNumber, final String employeeId, int yearsOfService){
        super(firstname, lastname, email, phoneNumber);
        this.employeeId = employeeId;
        this.yearsOfService = yearsOfService;
    }

    // TODO: implement getter for employeeId (no setter)

    public String employeeId() {
        return employeeId;
    }

    // TODO: implement getter and setter for yearsOfService

    public int yearsOfService() {
        return yearsOfService;
    }

    public void updateYearsOfService(int yearsOfService) {
        if (yearsOfService < 0){throw new IllegalArgumentException();}
        this.yearsOfService = yearsOfService;
    }

    public void setYearsOfService(int yearsOfService) {
        if (yearsOfService < 0) throw new IllegalArgumentException(" Can't be negative");
        this.yearsOfService = yearsOfService;
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + "\nEmployee ID: " + employeeId + "\nYears of Service: " + yearsOfService;
    }
    /**
     * Returns the monthly gross salary in Rands.
     *
     * @return monthly salary
     */
//    TODO: declare monthlySalary()
    public abstract double monthlySalary();

    /**
     * Returns a summary of this staff member's key duties.
     * Example: "Personal training sessions and fitness assessments"
     *
     * @return duties description
     */
//    TODO: declare duties()
    public abstract String duties();

    /**
     * NEW FEATURE (TDD): Returns whether this staff member currently
     * qualifies for the gym's loyalty bonus scheme. The rule differs
     * per concrete Staff type — see StaffTest for the expected contract.
     *
     * @return true if eligible for a bonus, false otherwise
     */
    public abstract boolean isEligibleForBonus();
}