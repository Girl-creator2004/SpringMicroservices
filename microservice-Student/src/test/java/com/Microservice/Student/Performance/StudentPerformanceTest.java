package com.Microservice.Student.Performance;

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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas de rendimiento:
 * Mide el tiempo de respuesta del sistema para operaciones críticas
 */
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class StudentPerformanceTest {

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
    void testCreateStudentPerformance() throws Exception {
        String newStudentJson = """
                {
                    "nombre": "Ana",
                    "apellidoP": "Lopez",
                    "apellidoM": "Gomez",
                    "cursoId": 3
                }
                """;

        long startTime = System.currentTimeMillis();

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newStudentJson))
                .andExpect(status().isCreated());

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("Tiempo de respuesta para crear estudiante: " + duration + " ms");
    }
}
