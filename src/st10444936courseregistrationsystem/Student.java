
package st10444936courseregistrationsystem;

import java.util.ArrayList;


public class Student extends Person {
    
    private ArrayList<Course> registeredCourses;
    
    //Declaration
    
    public Student(String firstName, String lastName, String gender, int studentID) {
        super(firstName, lastName, gender, studentID);
        registeredCourses = new ArrayList<>();
    }
    
    public void registerCourse(Course course) {
        registeredCourses.add(course);
    }
    
    public ArrayList<Course> getRegisteredCourses() {
        return registeredCourses;
    }
}
