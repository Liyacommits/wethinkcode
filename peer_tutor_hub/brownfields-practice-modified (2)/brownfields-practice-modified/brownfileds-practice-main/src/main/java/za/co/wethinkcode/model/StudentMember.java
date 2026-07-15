package za.co.wethinkcode.model;

public class StudentMember extends Member{

    public static final double MONTHLY_FEE = 149.00;

    // TODO: declare private field(s)
    private final String studentNumber;

    // TODO: implement constructor
    public StudentMember(final String firstname, final String lastname, String email, String phoneNumber, final String memberId, final String studentNumber){
        super(firstname, lastname, email, phoneNumber, memberId);
        this.studentNumber = studentNumber;
    }

    // TODO: implement getter for studentNumber

    public String studentNumber() {
        return studentNumber;
    }


    // TODO: override monthlyFee()
    @Override
    public double monthlyFee(){
        return MONTHLY_FEE;
    }


    // TODO: override accessLevel()
    @Override
    public String accessLevel(){
        return "Gym floor only";
    }

    @Override
    public String getAccessLevel() {
        return "Gym floor only";
    }

    // TODO: override role()
    @Override
    public String role(){
        return "Student Member";
    }


    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + "\nRole: " + role() + "Student number: " + studentNumber;
    }
}