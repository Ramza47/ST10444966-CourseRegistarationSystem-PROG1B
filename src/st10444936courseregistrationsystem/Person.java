
package st10444936courseregistrationsystem;


public class Person {
    
    // Declaration
    
    private String firstName, lastName, gender;
    private int studentID;
    
    // Constructior

    public Person(String firstName, String lastName, String gender, int studentID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.studentID = studentID;
    }
    
    // Getters 

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public int getStudentID() {
        return studentID;
    }

    
    //  Setters
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
    
    
}
