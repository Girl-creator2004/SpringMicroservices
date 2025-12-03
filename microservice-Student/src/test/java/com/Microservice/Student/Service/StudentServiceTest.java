package com.Microservice.Student.Service;

import com.Microservice.Student.Entity.Student;
import com.Microservice.Student.persistence.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias de StudentService usando JUnit 5 + Mockito.
 * Mockeamos el repositorio para no tocar base de datos.
 */
@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    // Inyección de la simulación en la clase que vamos a probar
    @InjectMocks
    private StudentService studentService;

    // Datos de prueba: estudiantes simulados
    private final Student s1 = new Student(1L, "Dixie", "Peña", "dixiedayanapenagonzalez@email.com", 1L);
    private final Student s2 = new Student(2L, "Sherlyn", "González", "sherlynpena@email.com", 1L);

    // Debe devolver todos los estudiantes que informe el repositorio
    @Test
    void testFindAll() {
        when(studentRepository.findAll()).thenReturn(Arrays.asList(s1, s2));

        // Ejecuta el metodo de prueba
        List<Student> result = studentService.findAll();

        assertEquals(2, result.size());
        assertEquals("Dixie", result.get(0).getNombre());
        verify(studentRepository, times(1)).findAll();
    }

    // Busca por ID y trae el estudiante esperado
    @Test
    void testFindById() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(s1));

        Student result = studentService.findById(1L);

        // Comprueba resultados
        assertNotNull(result);
        assertEquals("Dixie", result.getNombre());
        verify(studentRepository, times(1)).findById(1L);
    }

    // Persiste un estudiante y devuelve el guardado
    @Test
    void testSave() {
        // Configura la simulación para devolver s1 al guardar
        when(studentRepository.save(s1)).thenReturn(s1);

        Student result = studentService.save(s1);

        assertEquals("Dixie", result.getNombre());
        verify(studentRepository, times(1)).save(s1);
    }

    // Elimina por ID; aquí solo verificamos la invocación
    @Test
    void testDelete() {
        doNothing().when(studentRepository).deleteById(1L);

        studentService.delete(1L);

        verify(studentRepository, times(1)).deleteById(1L);
    }

    // Trae todos los estudiantes asociados a un curso
    @Test
    void testFindAllByIdCurso() {
        when(studentRepository.findAllByCursoId(1L)).thenReturn(Arrays.asList(s1, s2));

        List<Student> result = studentService.findAllByIdCurso(1L);

        assertEquals(2, result.size());
        verify(studentRepository, times(1)).findAllByCursoId(1L);
    }
}
