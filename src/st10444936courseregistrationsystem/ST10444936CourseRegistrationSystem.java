package st10444936courseregistrationsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class ST10444936CourseRegistrationSystem {
    
    // Declaration
    private ArrayList<Student> students;
    private ArrayList<Course> courses;
    
    // Constructor
    public ST10444936CourseRegistrationSystem() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
    }
    
    // Method to capture user input
    // This method is from the lecture
    
    public static Person capturePerson(Scanner input) {
        // Declaration
        String firstName, lastName, gender, courseName;
        int studentID;
        
        System.out.println("Capture Student details");
        System.out.println("==================================");
        
        System.out.println("Enter student first name: ");
        firstName =  input.nextLine();
        
        System.out.println("Enter student lastName: ");
        lastName  = input.nextLine();
        
        System.out.println("Enter student gender type: ");
        gender = input.nextLine();
        
        System.out.println("Enter student ID: ");
        studentID = Integer.parseInt(input.nextLine());
        
        System.out.println("Enter course: ");
        courseName = input.nextLine();
        
        return new Person(firstName, lastName, gender, studentID, courseName);
        
    }
    
    public void addStudent(Student s) {
        students.add(s);
    }
    
    public Student findStudentById(int studentID) {
       for(Student s :  students) {
           if (s.getStudentID() == (studentID)) {
               return s;
           }
       }
       return null;
   }
    
    // Method is from the lecture
    // Search student Method
    public static void searchPerson(ArrayList<Person> myPerson, Scanner input) {
        System.out.println("Enter student ID to search: ");
        int studentID = Integer.parseInt(input.nextLine());
        
        System.out.println("--------------------------");
        boolean found = false;
        
        for(Person register : myPerson) {
            if (register.getStudentID() == studentID) {
                System.out.println("Student ID: " + register.getStudentID());
                System.out.println("Student fistName: " + register.getFirstName());
                System.out.println("Student lastName: " + register.getLastName());
                System.out.println("Student gender: " + register.getGender());
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("NO student data could be found");
        }
        
    }
    
    
    // Delete Method
    
    public static void deleteStudent(ArrayList<Person> myPerson, Scanner input) {
        
        int studentID;
        System.out.println("Enter student ID to delete: ");
        studentID = Integer.parseInt(input.nextLine());

       Person toDelete = null;
        for (Person register : myPerson) {
            if (register.getStudentID() == studentID) {
                toDelete = register;
                break;
            }
        }

        if (toDelete == null) {
            System.out.println("Student ID not found.");
            return;
        }

        System.out.println("Are you sure you wwant to delete " + studentID + " from the system? Yes (y) to delete: ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            myPerson.remove(toDelete);         
            System.out.println("Student with ID: " + studentID + " was deleted!");
            
        } else {
            System.out.println("Student deletion cancelled.");
        }
        
    }
    
    

   public void addStudent(String firstName, String lastName, String gender, int studentID) {
       students.add(new Student(firstName, lastName, gender, studentID));
   }
    
   public void addCourse(String code, String firstName) {
       courses.add(new Course(code, firstName));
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
            
            
            System.out.println("Please select from one of the follwoing registration menu");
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
                      Person p = capturePerson(input);
                // Converts Person to Student and add
                Student s = new Student(p.getFirstName(), p.getLastName(), p.getGender(), p.getStudentID());
                system.addStudent(s);
                    break;
                case 2:
                   searchPerson(myPerson, input);
                    break;
                case 3:
                    system.registerStudentToCourse(input);
                    break;
                case 4:
                    deleteStudent(myPerson, input);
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
// The Independent Institute of Education (IIE), 2025. JAVA Programming. The Independent Institute of Eucation. Available at: https://mystudies.iie.edu.za/d2l/le/lessons/40478/topics/3601382 [Accessed 29 August 2025].