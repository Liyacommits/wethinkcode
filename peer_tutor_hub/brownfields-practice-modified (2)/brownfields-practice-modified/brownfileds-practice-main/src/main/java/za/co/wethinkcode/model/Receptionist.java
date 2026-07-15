package za.co.wethinkcode.model;

public class Receptionist extends Staff {

    public static final double MONTHLY_SALARY = 12000.00;

    // TODO: declare private field(s)
    private String shift;

    // TODO: implement constructor
    public Receptionist(final String firstname, final String lastname, String email, String phoneNumber, final String employeeId, int yearsOfService, String shift){
        super(firstname, lastname, email, phoneNumber, employeeId, yearsOfService);
        this.shift = shift;
    }

    // TODO: implement getter and setter for shift
    public String shift(){
        return shift;
    }





    // TODO: override monthlySalary()
    @Override
    public double monthlySalary(){
        return MONTHLY_SALARY ;
    }

    // TODO: override duties()
    @Override
    public String duties(){
        return "Member check-in, phone enquiries, and administrative tasks";
    }

    // TODO (NEW FEATURE - TDD): Receptionists are never eligible for the
    // loyalty bonus scheme, regardless of years of service.
    @Override
    public boolean isEligibleForBonus(){
        return false;
    }


    // TODO: override role()
    @Override
    public String role(){
        return "Receptionist (" + shift + " shift)";
    }

    @Override
    public String getRole(){
        return "Receptionist (" + shift + " shift)";
    }

    // TODO: override toString()

    @Override
    public String toString() {
        return super.toString() + "\nShift: " + shift;
    }
}