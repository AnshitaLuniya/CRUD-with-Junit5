package com.trh.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.trh.entity.Student;
import com.trh.repository.StudentRepository;

@SpringBootTest
@Transactional
@Rollback  // rollback after each test so DB remains clean
class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepo;

    // ============================
    // Test: Add Student
    // ============================
    @Test
    void testAddStudent() {
        Student s = new Student();
        s.setName("John");
        s.setEmail("john@gmail.com");
        s.setCourse("Java");

        Student saved = studentService.addStudent(s);

        assertNotNull(saved.getId());
        assertEquals("John", saved.getName());
    }

    // ============================
    // Test: Get All Students
    // ============================
    @Test
    void testGetAllStudents() {
        studentRepo.save(new Student(0, "A", "a@gmail.com", "Java"));
        studentRepo.save(new Student(0, "B", "b@gmail.com", "Python"));

        List<Student> list = studentService.getAllStudents();

        assertTrue(list.size() >= 2);
    }

    // ============================
    // Test: Get Student By ID
    // ============================
    @Test
    void testGetStudentById() {
        Student s = studentRepo.save(new Student(0, "Riya", "r@gmail.com", "SQL"));

        Student result = studentService.getStudentById(s.getId());

        assertNotNull(result);
        assertEquals("Riya", result.getName());
    }

    // ============================
    // Test: Update Student
    // ============================
    @Test
    void testUpdateStudent() {
        Student s = studentRepo.save(new Student(0, "Sam", "sam@gmail.com", "React"));

        Student updatedDetails = new Student();
        updatedDetails.setName("Sam Updated");
        updatedDetails.setEmail("samupdated@gmail.com");
        updatedDetails.setCourse("Spring Boot");

        Student updated = studentService.updateStudent(s.getId(), updatedDetails);

        assertNotNull(updated);
        assertEquals("Sam Updated", updated.getName());
        assertEquals("Spring Boot", updated.getCourse());
    }

    // ============================
    // Test: Delete Student
    // ============================
    @Test
    void testDeleteStudent() {
        Student s = studentRepo.save(new Student(0, "Mark", "m@gmail.com", "C++"));

        studentService.deleteStudent(s.getId());

        assertFalse(studentRepo.existsById(s.getId()));
    }
}
