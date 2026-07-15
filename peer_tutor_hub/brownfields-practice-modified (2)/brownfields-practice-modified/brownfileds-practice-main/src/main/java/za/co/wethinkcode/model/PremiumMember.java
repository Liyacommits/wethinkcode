package za.co.wethinkcode.model;

public class PremiumMember extends Member {

    public static final double MONTHLY_FEE = 699.00;

    // TODO: declare private field(s)
    private boolean personalTrainerAssigned;

    // TODO: implement constructor
    public PremiumMember(final String firstname, final String lastname, String email, String phoneNumber, final String memberId){
        super(firstname, lastname, email, phoneNumber, memberId);
        this.personalTrainerAssigned = false;
    }

    // TODO: implement getter and setter for personalTrainerAssigned


    public boolean isPersonalTrainerAssigned() {
        return personalTrainerAssigned;
    }

    public void assignPersonalTrainer(boolean Trainer){
        this.personalTrainerAssigned = Trainer;
    }

    // TODO: override monthlyFee()
    @Override
    public double monthlyFee(){
        return MONTHLY_FEE;
    }

    // TODO: override accessLevel()
    @Override
    public String accessLevel(){
        return "Full access: gym floor, cardio, classes, and pool";
    }

    @Override
    public String getAccessLevel() {
        return "Full access: gym floor, cardio, classes, and pool";
    }

    // TODO: override role()
    @Override
    public String role(){
        return "Premium Member";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + "\nRole: " + role() + (personalTrainerAssigned ? "\nPersonal Trainer assigned" : "\nNo personal trainer assigned");
    }

    // TODO (NEW FEATURE - TDD): loyal Premium members get 10% off.
    // A member with 12 or more months of tenure should receive a 10%
    // discount on MONTHLY_FEE; otherwise they pay the full fee.
    // This stub always returns 0.0 — see MemberTest for the failing
    // tests that define the expected behaviour.
    public double discountedFee(int monthsAsMember){
        if (monthsAsMember >= 12) {
            System.out.println(10/100);
            return MONTHLY_FEE * 0.9;
        }
        return MONTHLY_FEE;
    }
}