package com.trh.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.trh.entity.Student;
import com.trh.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private ObjectMapper objectMapper;

    private Student student;

    @BeforeEach
    void setup() {
        studentRepo.deleteAll(); // Clean table before each test

        student = new Student();
        student.setName("John Doe");
        student.setEmail("john@test.com");
        student.setCourse("Java");

        student = studentRepo.save(student);  // Insert 1 record
    }

    // ---------------------- POST /addStudents ----------------------
    @Test
    void testAddStudent() throws Exception {
        Student newStudent = new Student();
        newStudent.setName("Amit");
        newStudent.setEmail("amit@test.com");
        newStudent.setCourse("Python");

        mockMvc.perform(post("/addStudents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newStudent)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Amit"))
                .andExpect(jsonPath("$.email").value("amit@test.com"))
                .andExpect(jsonPath("$.course").value("Python"));
    }

    // ---------------------- GET /getAllStudents ----------------------
    @Test
    void testGetAllStudents() throws Exception {
        mockMvc.perform(get("/getAllStudents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1)); // One record from setup()
    }

    // ---------------------- GET /getStudentById/{id} ----------------------
    @Test
    void testGetStudentById() throws Exception {
        mockMvc.perform(get("/getStudentById/" + student.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    // ---------------------- PUT /updateStudent/{id} ----------------------
    @Test
    void testUpdateStudent() throws Exception {
        Student updated = new Student();
        updated.setName("Updated Name");
        updated.setEmail("updated@test.com");
        updated.setCourse("Spring Boot");

        mockMvc.perform(put("/updateStudent/" + student.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Name"))
                .andExpect(jsonPath("$.email").value("updated@test.com"))
                .andExpect(jsonPath("$.course").value("Spring Boot"));
    }

    // ---------------------- DELETE /deleteStudent/{id} ----------------------
    @Test
    void testDeleteStudent() throws Exception {
        mockMvc.perform(delete("/deleteStudent/" + student.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string("Student deleted successfully"));

        Optional<Student> deletedStudent = studentRepo.findById(student.getId());
        assert(deletedStudent.isEmpty());
    }
}
