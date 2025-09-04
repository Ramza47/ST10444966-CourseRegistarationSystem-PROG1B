package st10444936courseregistrationsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ST10444936CourseRegistrationSystemTest {

    private ST10444936CourseRegistrationSystem system;

    @BeforeEach
    public void setUp() {
        system = new ST10444936CourseRegistrationSystem();
    }

    @Test
    public void testCapturePerson() {
        String simulatedInput = "John\nDoe\nMale\n123\n";
        InputStream in = new ByteArrayInputStream(simulatedInput.getBytes());
        Person p = ST10444936CourseRegistrationSystem.capturePerson(new java.util.Scanner(in));

        assertNotNull(p);
        assertEquals("John", p.getFirstName());
        assertEquals("Doe", p.getLastName());
        assertEquals("Male", p.getGender());
        assertEquals(123, p.getStudentID());
    }

    @Test
    public void testAddStudent_Student() {
        Student s = new Student("Alice", "Smith", "Female", 101);
        system.addStudent(s);

        Student found = system.findStudentById(101);
        assertNotNull(found);
        assertEquals("Alice", found.getFirstName());
    }

    @Test
    public void testFindStudentById() {
        Student s = new Student("Bob", "Brown", "Male", 202);
        system.addStudent(s);

        Student found = system.findStudentById(202);
        assertNotNull(found);
        assertEquals("Bob", found.getFirstName());

        Student notFound = system.findStudentById(999);
        assertNull(notFound);
    }

    @Test
    public void testSearchPerson() {
        ArrayList<Person> people = new ArrayList<>();
        Student s = new Student("Charlie", "Davis", "Male", 303);
        people.add(s);

        // Just test that method does not throw exception
        ST10444936CourseRegistrationSystem.searchPerson(people, 
            new java.util.Scanner(new ByteArrayInputStream("303\n".getBytes())));
    }

    @Test
    public void testDeleteStudent() {
        ArrayList<Person> people = new ArrayList<>();
        Student s = new Student("Diana", "Evans", "Female", 404);
        people.add(s);

        // Simulate user confirming deletion
        String simulatedInput = "404\ny\n";
        ST10444936CourseRegistrationSystem.deleteStudent(
            people,
            new java.util.Scanner(new ByteArrayInputStream(simulatedInput.getBytes()))
        );

        assertTrue(people.isEmpty());
    }

    @Test
    public void testAddStudent_4args() {
        system.addStudent("Eve", "Foster", "Female", 505);
        Student s = system.findStudentById(505);
        assertNotNull(s);
        assertEquals("Eve", s.getFirstName());
    }

    @Test
    public void testAddCourse() {
        system.addCourse("CS101", "Computer Science");
        Course c = system.findCourseByCode("CS101");
        assertNotNull(c);
        assertEquals("Computer Science", c.getCourseName());
    }

    @Test
    public void testFindCourseByCode() {
        system.addCourse("MATH202", "Mathematics");
        Course c = system.findCourseByCode("MATH202");
        assertNotNull(c);
        assertEquals("Mathematics", c.getCourseName());

        Course notFound = system.findCourseByCode("XYZ");
        assertNull(notFound);
    }

    @Test
    public void testRegisterStudentToCourse() {
        Student s = new Student("Frank", "Green", "Male", 606);
        system.addStudent(s);
        system.addCourse("ENG101", "English");

        String simulatedInput = "606\nENG101\n";
        system.registerStudentToCourse(new java.util.Scanner(new ByteArrayInputStream(simulatedInput.getBytes())));

        assertFalse(s.getRegisteredCourses().isEmpty());
        assertEquals("ENG101", s.getRegisteredCourses().get(0).getCourseCode());
    }

    @Test
    public void testGenerateReport() {
        Student s = new Student("Grace", "Hill", "Female", 707);
        system.addStudent(s);
        system.addCourse("HIST101", "History");
        s.registerCourse(system.findCourseByCode("HIST101"));

        // Just ensure method runs without exception
        system.generateReport();
    }

    @Test
    public void testMain() {
        // Main method starts an infinite loop with Scanner.
        // For unit testing, we generally avoid calling main().
        // Here we just check that it exists and can be called with empty args.
        assertDoesNotThrow(() -> ST10444936CourseRegistrationSystem.main(new String[]{}));
    }

   
}
