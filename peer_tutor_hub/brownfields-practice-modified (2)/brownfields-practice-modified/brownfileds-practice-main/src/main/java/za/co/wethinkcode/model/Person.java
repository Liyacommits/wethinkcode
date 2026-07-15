package za.co.wethinkcode.model;

/**
 * Abstract base class representing any person associated with the gym,
 * whether a member or a staff member.
 *
 * <p>This is the root of the entire class hierarchy. It holds state and
 * behaviour that is truly common to every person in the system.
 *
 * <p>TODO: Implement this abstract class with proper encapsulation.
 *
 * <p>Requirements:
 * <ul>
 *   <li>Fields (all private):
 *     <ul>
 *       <li>firstName (String)  – immutable after construction</li>
 *       <li>lastName  (String)  – immutable after construction</li>
 *       <li>email     (String)  – mutable</li>
 *       <li>phoneNumber (String) – mutable</li>
 *     </ul>
 *   </li>
 *   <li>Constructor: accepts firstName, lastName, email, phoneNumber</li>
 *   <li>Getters for all four fields; NO setters for firstName or lastName</li>
 *   <li>Setters for email and phoneNumber</li>
 *   <li>getFullName() – convenience method returning firstName + " " + lastName</li>
 *   <li>toString() – returns a readable summary including full name and email</li>
 *   <li>Abstract method: getRole() – every subclass must describe its own role</li>
 * </ul>
 */
public abstract class Person {

    // TODO: declare private fields
    private final String firstName;
    private final String lastName;
    private String email;
    private String phoneNumber;

    // TODO: implement constructor
//    public Person(final String firstname, final String lastname, String email, String phoneNumber ){
//        this.firstName = firstname;
//        this.lastName = lastname;
//        this.email = email;
//        this.phoneNumber = phoneNumber;
//    }
    // TODO: implement getters (no setters for firstName / lastName)

    public String firstName() {
        return firstName;
    }

    public String lastName(){
        return lastName;
    }


    // TODO: implement setters for email and phoneNumber
    public String email(){
        return email;
    }

    public String phoneNumber() {
        return phoneNumber;
    }

    public void addPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void addEmail(String email) {
        this.email = email;
    }

    // TODO: implement getFullName()
    public String getFullName(){
        return firstName + " " + lastName;
    }

    public String fullName(){
        return firstName + " " + lastName;
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return "Full name: " + getFullName() + "\nemail: " + email() + "\nphone number: " + phoneNumber;
    }

    /**
     * Returns a short description of this person's role in the gym.
     * Example return values: "Basic Member", "Senior Trainer", "Front-Desk Receptionist"
     *
     * @return role description
     */
    public abstract  String role();
    public abstract String getRole();
}