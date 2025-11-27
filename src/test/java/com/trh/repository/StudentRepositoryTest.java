package com.trh.repository;

import com.trh.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")  // This ensures H2 database is used
public class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void testSaveStudent() {
        Student student = new Student(0, "John", "john@gmail.com", "Java");
        Student savedStudent = studentRepository.save(student);

        assertNotNull(savedStudent.getId());
        assertEquals("John", savedStudent.getName());
    }

    @Test
    void testFindAllStudents() {
        studentRepository.save(new Student(0, "John", "john@gmail.com", "Java"));
        studentRepository.save(new Student(0, "David", "david@gmail.com", "Python"));

        List<Student> list = studentRepository.findAll();

        assertEquals(2, list.size());
    }

    @Test
    void testFindStudentById() {
        Student student = studentRepository.save(new Student(0, "John", "john@gmail.com", "Java"));

        Optional<Student> found = studentRepository.findById(student.getId());

        assertTrue(found.isPresent());
        assertEquals("John", found.get().getName());
    }

    @Test
    void testDeleteStudent() {
        Student student = studentRepository.save(new Student(0, "John", "john@gmail.com", "Java"));

        studentRepository.deleteById(student.getId());

        Optional<Student> found = studentRepository.findById(student.getId());
        assertFalse(found.isPresent());
    }
}
