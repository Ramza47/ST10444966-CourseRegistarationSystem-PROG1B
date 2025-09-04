package st10444936courseregistrationsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class ST10444936CourseRegistrationSystem {
    
        // Data storage
    private ArrayList<Student> students;
    private ArrayList<Course> courses;

    public ST10444936CourseRegistrationSystem() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
    }

    // Capture new student details
    public static Student captureStudent(Scanner input) {
        System.out.println("Capture Student details");
        System.out.println("==================================");

        System.out.print("Enter student first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter student last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter student gender: ");
        String gender = input.nextLine();

        int studentID;
        while (true) {
            System.out.print("Enter student ID: ");
            try {
                studentID = Integer.parseInt(input.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID, please enter a number.");
            }
        }

        return new Student(firstName, lastName, gender, studentID);
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findStudentById(int studentID) {
        for (Student s : students) {
            if (s.getStudentID() == studentID) {
                return s;
            }
        }
        return null;
    }

    public void searchStudent(Scanner input) {
        System.out.print("Enter student ID to search: ");
        int studentID = Integer.parseInt(input.nextLine());

        Student s = findStudentById(studentID);
        if (s != null) {
            System.out.println("Student ID: " + s.getStudentID());
            System.out.println("Student firstName: " + s.getFirstName());
            System.out.println("Student lastName: " + s.getLastName());
            System.out.println("Student gender: " + s.getGender());
        } else {
            System.out.println("No student data could be found.");
        }
    }

    public void deleteStudent(Scanner input) {
        System.out.print("Enter student ID to delete: ");
        int studentID = Integer.parseInt(input.nextLine());

        Student s = findStudentById(studentID);
        if (s == null) {
            System.out.println("Student ID not found.");
            return;
        }

        System.out.print("Are you sure you want to delete " + studentID + " from the system? (y to confirm): ");
        String confirm = input.nextLine();
        if (confirm.equalsIgnoreCase("y")) {
            students.remove(s);
            System.out.println("Student with ID: " + studentID + " was deleted!");
        } else {
            System.out.println("Student deletion cancelled.");
        }
    }

    public void addStudent(String firstName, String lastName, String gender, int studentID) {
        students.add(new Student(firstName, lastName, gender, studentID));
    }

    public void addCourse(String code, String courseName) {
        courses.add(new Course(code, courseName));
    }

    public Course findCourseByCode(String code) {
        for (Course c : courses) {
            if (c.getCourseCode().equals(code)) {
                return c;
            }
        }
        return null;
    }

    public void registerStudentToCourse(Scanner input) {
        System.out.print("Enter student ID: ");
        int studentID = Integer.parseInt(input.nextLine());
        System.out.print("Enter course code: ");
        String courseCode = input.nextLine();

        Student s = findStudentById(studentID);
        Course c = findCourseByCode(courseCode);

        if (s != null && c != null) {
            s.registerCourse(c);
            System.out.println("Student " + s.getFirstName() + " registered for " + c.getCourseName());
        } else {
            System.out.println("Student or Course not found.");
        }
    }

    public void generateReport() {
        System.out.println("\n==== Course Registration Report =====");
        int counter = 1;
        for (Student s : students) {
            System.out.println("\nStudent " + counter++);
            System.out.println("Name: " + s.getFirstName() + " " + s.getLastName() + " (ID: " + s.getStudentID() + ")");
            if (s.getRegisteredCourses().isEmpty()) {
                System.out.println(" No courses registered.");
            } else {
                for (Course c : s.getRegisteredCourses()) {
                    System.out.println(" - " + c.getCourseCode() + ": " + c.getCourseName());
                }
            }
        }
        System.out.println("=====================================");
    }
    

    public static void main(String[] args) {
        ST10444936CourseRegistrationSystem system = new ST10444936CourseRegistrationSystem();

        // Declaration
        
        String start;      
        int choice;
       

        ArrayList<Person> myPerson = new ArrayList<>();
        Scanner input = new Scanner(System.in);



        while (true) {
            System.out.println("\n==== Course Registration Menu ====");
            
            System.out.println("Enter (1) to launch menu or any other key to exit the registration");
            start = input.nextLine();
            if(!start.equals("1")) {
                closeApp();
            }
            
            
            System.out.println("Please select from one of the following registration menu");
            System.out.println("1. Add  Student");
            System.out.println("2. Search student");
            System.out.println("3. Register Student to Course");
            System.out.println("4. Delete student.");
            System.out.println("5. Display Report");
            System.out.println("6. Exit");
            
            System.out.println("Enter Choice");
           
            choice = Integer.parseInt(input.nextLine());
           

            switch (choice) {
                case 1:
                      system.addStudent(captureStudent(input));
                    break;
                case 2:
                   system.searchStudent(input);
                    break;
                case 3:
                    system.registerStudentToCourse(input);
                    break;
                case 4:
                    system.deleteStudent(input);
                    break;
                case 5:
                    system.generateReport();
                    break;
                case 6: 
                    closeApp();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    public static void closeApp() {
        System.out.println("Exiting application...");
        System.exit(0);
    }

}


// Reference List
// w3Schools - https://www.w3schools.com/java/java_arraylist.asp
// The Independent Institute of Education (IIE), 2025. JAVA Programming. The Independent Institute of Eucation. Available at: https://mystudies.iie.edu.za/d2l/le/lessons/40478/topics/3601382 [Accessed 29 August 2025].