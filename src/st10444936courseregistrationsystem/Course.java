
package st10444936courseregistrationsystem;


public class Course {
    
    // Declaration
    
    private String courseCode;
    private String courseName;
    
    // Constructor

    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }
    
    public String getCourseCode() {
        return courseCode;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
}
