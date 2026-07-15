package za.co.wethinkcode.model;

public class Trainer extends Staff{

    public static final double BASE_SALARY       = 18000.00;
    public static final double SALARY_PER_YEAR   = 500.00;

    // TODO: declare private field(s)
    private String specialisation;
    private final String certification;


    // TODO: implement constructor
    public Trainer(final String firstname, final String lastname, String email, String phoneNumber, final String employeeId, int yearsOfService, String specialisation, String certification){
        super(firstname, lastname, email, phoneNumber, employeeId, yearsOfService);
        this.specialisation = specialisation;
        this.certification = certification;
    }


    // TODO: implement getters and setter for specialisation
    public String specialisation(){
        return specialisation;
    }

    public void addSpecialisation(String specialisation){
        this.specialisation = specialisation;

    }

    // TODO: implement getter for certification
    public String certification(){
        return certification;
    }

    // TODO: override monthlySalary()
    @Override
    public double monthlySalary(){
        return BASE_SALARY + ((yearsOfService()) * SALARY_PER_YEAR);
    }

    // TODO: override duties()
    @Override
    public String duties(){
        return "Personal training sessions and fitness assessments";
    }

    // TODO (NEW FEATURE - TDD): a Trainer becomes eligible for a loyalty bonus
    // once they have 5 or more years of service. This stub is intentionally
    // incomplete — see StaffTest for the failing tests that define the contract.
    @Override
    public boolean isEligibleForBonus(){
        if (yearsOfService() >= 5){
            return true;
        }
        return false;
    }

    // TODO: override role()
    @Override
    public String role(){
        return "Trainer (" + specialisation + ")";
    }

    @Override
    public String getRole(){
        return "Trainer (" + specialisation + ")";
    }

    // TODO: override toString()

    @Override
    public String toString() {
        return super.toString() + "\nSpecialisation: " +specialisation + "\nCertification :" + certification;
    }
}