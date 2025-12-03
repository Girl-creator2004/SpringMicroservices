package com.Microservice.Student.Security;

import com.Microservice.Student.Entity.Student;
import com.Microservice.Student.persistence.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas de seguridad:
 * Verifica que los endpoints estén protegidos y respondan correctamente
 * ante solicitudes con o sin autenticación.
 */
@SpringBootTest
@AutoConfigureMockMvc
class StudentSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    private Student savedStudent;

    @BeforeEach
    void setup() {
        studentRepository.deleteAll();
        // Crear un estudiante para pruebas
        Student student = new Student();
        student.setNombre("Test");
        student.setApellidoP("User");
        student.setApellidoM("Security");
        student.setCursoId(1L);
        savedStudent = studentRepository.save(student);
    }

    @Test
    void whenAccessWithoutAuth_thenUnauthorized() throws Exception {
        // Sin autenticación, debe responder 401
        mockMvc.perform(get("/api/students/" + savedStudent.getId()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void whenDeleteWithoutAuth_thenUnauthorized() throws Exception {
        // DELETE sin autenticación → 401
        mockMvc.perform(delete("/api/students/" + savedStudent.getId()))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "USER")
    void whenDeleteWithUserRole_thenForbidden() throws Exception {
        // DELETE con rol USER → 403 Forbidden
        mockMvc.perform(delete("/api/students/" + savedStudent.getId()))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void whenDeleteWithAdminRole_thenSuccess() throws Exception {
        // DELETE con rol ADMIN → 204 No Content
        mockMvc.perform(delete("/api/students/" + savedStudent.getId()))
                .andExpect(status().isNoContent());
    }
}
