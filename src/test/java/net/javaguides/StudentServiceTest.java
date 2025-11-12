package net.javaguides;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    @Test
    public void getStudentsTest(){
        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "");
        studentService.addStudent(student);
        List<Student> listOfStudents = studentService.getStudents();
        boolean actualResult = !listOfStudents.isEmpty();

        assertTrue(actualResult);

        //assertTrue(() -> actualResult);

        //assertTrue(actualResult, "List of students is not empty!");//imprime mensaje cuando falla

        //assertTrue(()-> actualResult, "List  of students is not empty");

        //assertTrue(actualResult, () -> "List of students is not empty!");

        //assertTrue(()-> actualResult, ()->"List of students is not empty!");
    }

    @Test
    public void getStudentsUsingAssertFalse(){
        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "");
        studentService.addStudent(student);
        List<Student> listOfStudents = studentService.getStudents();
        boolean actualResult = listOfStudents.isEmpty();

        assertFalse(actualResult); //es lo mismo que el anterior pero funciona si se le pasa un false
    }

    @Test
    public void getStudentByIdTestUsingAssertNull(){
        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "");
        studentService.addStudent(student);
        Student actualObject = studentService.getStudentById(2);

        //assertNull(actualObject);

        //assertNull(actualObject,"Estudent object is not null");

        assertNull(actualObject, () -> "Estudent object is not null");
    }

    @Test
    public void getStudentByIdTestUsingAssertNotNull(){
        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "");
        studentService.addStudent(student);
        Student actualObject = studentService.getStudentById(1);

        //assertNotNull(actualObject);

        //assertNotNull(actualObject,"Estudent object is not null");

        assertNotNull(actualObject, () -> "Estudent object is null");
    }

    @Test
    public void getStudentByIdTestUsingAssertEquals(){
        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "");
        studentService.addStudent(student);
        Student actualObject = studentService.getStudentById(1);

        //assertEquals(1, actualObject.getId());

        //assertEquals(1, actualObject.getId(), "Student id is not equal");

        //assertEquals(1, actualObject.getId(), () -> "Student id is not equal");

        //assertEquals("Ramesh", actualObject.getName());

        assertEquals(student, actualObject);
    }

    @Test
    public void getStudentByIdTestUsingAssertNotEquals(){
        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "");
        studentService.addStudent(student);
        Student actualObject = studentService.getStudentById(2);

        //assertNotEquals(1, actualObject.getId());

        //assertNotEquals(1, actualObject.getId(), "Student id is not equal");

        //assertNotEquals(1, actualObject.getId(), () -> "Student id is not equal");

        //assertNotEquals("Ramesh", actualObject.getName());

        assertNotEquals(student, actualObject);
    }

    @Test
    public void getStudentByNameTestUsingAssertThrows(){

        StudentService studentService = new StudentService();
        Student student = new Student(1, "Ramesh", "Science");
        studentService.addStudent(student);

        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentByName("Jose");
        });

        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentByName("Jose");
        }, "StudentNotFoundException should be thrown");

        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentByName("Ramesh");
        }, () -> "StudentNotFoundException should be thrown");

    }

}