package za.co.wethinkcode.model;

public class BasicMember extends Member {

    public static final double MONTHLY_FEE = 299.00;


    // TODO: implement constructor
    public BasicMember(final String firstname, final String lastname, String email, String phoneNumber, final String memberId){
        super(firstname, lastname, email, phoneNumber, memberId);
    }

    // TODO: override monthlyFee()
    @Override
    public double monthlyFee(){
        return MONTHLY_FEE;
    }

    // TODO: override accessLevel()
    @Override
    public String accessLevel(){
        return "Gym floor and cardio area only";
    }

    @Override
    public String getAccessLevel() {
        return "Gym floor and cardio area only";
    }

    // TODO: override role()
    @Override
    public String role(){
        return "Basic Member";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + "\nRole: " + role();
    }
}