package com.Microservice.Student.Controller;

import com.Microservice.Student.Entity.Student;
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

// Pruebas de integración para StudentController.

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) //
@Transactional // Asegura que cada prueba no afecte la base de datos real y se revierta al final
class StudentControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc; // Simula peticiones HTTP a los endpoints

    @Autowired
    private StudentRepository studentRepository; // Repositorio usado para el manejo de datos de prueba

    /**
     * Configuración antes de cada prueba:
     * - Limpia la base de datos.
     * - Inserta dos estudiantes de ejemplo.
     */
    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();

        studentRepository.save(
                Student.builder()
                        .nombre("Dixie")
                        .apellidoP("Peña")
                        .apellidoM("González")
                        .cursoId(1L)
                        .build()
        );

        studentRepository.save(
                Student.builder()
                        .nombre("Sherlyn")
                        .apellidoP("Peña")
                        .apellidoM("González")
                        .cursoId(1L)
                        .build()
        );
    }

    //Test para obtener todos los estudiantes.
    @Test
    void testGetAllStudents() throws Exception {
        mockMvc.perform(get("/api/students/all") //Endpoint corregido
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))))
                .andExpect(jsonPath("$[0].nombre", is("Dixie")));
    }

    /**
     * Test para obtener un estudiante por ID.
     * Se guarda un estudiante primero para asegurar que exista un ID válido.
     */
    @Test
    void testGetStudentById() throws Exception {
        Student estudiante = studentRepository.save(
                Student.builder()
                        .nombre("Dixie")
                        .apellidoP("Peña")
                        .apellidoM("González")
                        .cursoId(1L)
                        .build()
        );

        Long id = estudiante.getId();

        mockMvc.perform(get("/api/students/" + id)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre", is("Dixie")))
                .andExpect(jsonPath("$.apellidoP", is("Peña")));
    }

    /**
     * Test para crear un nuevo estudiante usando POST.
     */
    @Test
    void testCreateStudent() throws Exception {
        String newStudentJson = """
            {
                "nombre": "Carlos",
                "apellidoP": "Morales",
                "apellidoM": "González",
                "cursoId": 2
            }
        """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newStudentJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre", is("Carlos")))
                .andExpect(jsonPath("$.apellidoP", is("Morales")));
    }

    /**
     * Test para eliminar un estudiante usando DELETE.
     * Primero se crea un estudiante para asegurar que exista un ID válido.
     */
    @Test
    void testDeleteStudent() throws Exception {
        Student estudiante = studentRepository.save(
                Student.builder()
                        .nombre("Sherlyn")
                        .apellidoP("Peña")
                        .apellidoM("González")
                        .cursoId(1L)
                        .build()
        );

        Long id = estudiante.getId();

        mockMvc.perform(delete("/api/students/" + id))
                .andExpect(status().isNoContent());
    }
}
