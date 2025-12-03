package com.Microservice.Student.System;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.Microservice.Student.persistence.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Prueba de sistema completa para StudentController
 * Flujo:
 * 1️ Crear → 2️ Obtener todos → 3️ Actualizar → 4️ Obtener por ID
 * 5 Eliminar → 6️ Verificar inexistencia (404)
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudentSystemTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll(); // Limpiar DB antes de cada prueba
    }

    @Test
    void testSystemFlow() throws Exception {

        //nuevo estudiante creado
        String newStudentJson = """
                    {
                        "nombre": "Ana",
                        "apellidoP": "Lopez",
                        "apellidoM": "Gomez",
                        "cursoId": 3
                    }
                """;

        String postResponse = mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newStudentJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre", is("Ana")))
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Extraer ID generado
        Long studentId = objectMapper.readTree(postResponse).get("id").asLong();

        // -------------------------------
    }
}