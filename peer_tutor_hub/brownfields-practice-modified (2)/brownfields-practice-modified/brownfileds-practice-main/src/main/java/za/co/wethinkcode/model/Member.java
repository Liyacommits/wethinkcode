package za.co.wethinkcode.model;

public abstract class Member extends Person {

    // TODO: declare private fields
    private final String memberId;
    private boolean active;

    public Member(String firstname, String lastname, String email, String phoneNumber, String memberId) {
        super(firstname, lastname, email, phoneNumber);
        this.memberId = memberId;
    }

    // TODO: implement constructor
//    public Member(final String firstname, String phoneNumber, final String memberId){
//        super(firstname, lastname, email, phoneNumber);
//        this.memberId = memberId;
//        this.active = true;
//    }

    // TODO: implement getter for memberId

    public String memberId() {
        return memberId;
    }

    // TODO: implement getter and setter for active

    public boolean isActive() {
        return active;
    }

    public void makeActive(boolean status){

        this.active = status;
    }


    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + "\nMember ID: " + memberId + "\nActive Status: " + active;
    }

    /**
     * Returns the monthly membership fee in Rands.
     *
     * @return monthly fee
     */
//    TODO: declare monthlyFee()
    public abstract double monthlyFee();

    /**
     * Returns a description of the gym areas this member may access.
     * Example: "Gym floor and cardio area only"
     *
     * @return access level description
     */
//    TODO: declare getAccessLevel()
    public abstract String accessLevel();
    public abstract String getAccessLevel();


    @Override
    public String role() {
        return "";
    }

    @Override
    public String getRole() {
        return "";
    }
}