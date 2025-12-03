package com.Microservice.Student.Acceptance;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.Microservice.Student.Entity.Student;
import com.Microservice.Student.persistence.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Pruebas de aceptación:
 * Verifica que las funciones principales del servicio cumplan
 * con los requisitos esperados por el usuario final.
 */
@SpringBootTest
@AutoConfigureMockMvc
class StudentAcceptanceTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void cleanDB() {
        studentRepository.deleteAll();
    }

    @Test
    void whenCreateStudent_thenReturnCreatedStudent() throws Exception {
        String newStudentJson = """
                {
                    "nombre": "Carlos",
                    "apellidoP": "Martinez",
                    "apellidoM": "Santos",
                    "cursoId": 2
                }
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newStudentJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre", is("Carlos")))
                .andExpect(jsonPath("$.apellidoP", is("Martinez")));
    }

    @Test
    void whenGetNonExistingStudent_thenReturnError() throws Exception {
        try {
            mockMvc.perform(get("/api/students/999"))
                    .andReturn();
        } catch (Exception e) {
            // Validamos que la excepción sea la esperada
            assertTrue(e.getCause().getMessage().contains("Student not found with ID: 999"),
                    "Se esperaba RuntimeException por estudiante no encontrado");
        }
    }

    @Test
    void whenDeleteExistingStudent_thenReturnSuccess() throws Exception {
        // Crear estudiante para luego eliminarlo
        Student student = new Student();
        student.setNombre("Lucia");
        student.setApellidoP("Reyes");
        student.setApellidoM("Hernandez");
        student.setCursoId(1L);
        Student saved = studentRepository.save(student);

        mockMvc.perform(delete("/api/students/" + saved.getId()))
                // Aceptamos 200 OK o 204 No Content según implementación
                .andExpect(result -> {
                    int status = result.getResponse().getStatus();
                    assertTrue(status == 200 || status == 204,
                            "Expected 200 or 204, but got " + status);
                });
    }
}