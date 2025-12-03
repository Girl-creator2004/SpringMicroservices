package com.Microservice.Student.Controller;

import com.Microservice.Student.Entity.Student;
import com.Microservice.Student.Service.IStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4321", "http://localhost:4200/"})
// Habilita CORS para tus frontends locales

public class StudentController {

    @Autowired
    private IStudentService studentService; // Inyectamos la capa de negocio para no meter lógica en el controlador

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        // Recibimos el JSON del alumno, lo persistimos y respondemos 201 (creado)
        Student saved = studentService.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping ("/all")
    public ResponseEntity<?> findAllStudent(){
        // Respuesta 200 con la lista completa; simple y directo
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student found = studentService.findById(id);
        return ResponseEntity.ok(found);
    }

    @GetMapping("/curso/{idCurso}")
    public ResponseEntity<List<Student>> getStudentsByCurso(@PathVariable Long idCurso) {
        // Devuelve todos los alumnos asociados a un curso concreto
        return ResponseEntity.ok(studentService.findAllByIdCurso(idCurso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
        Student existing = studentService.findById(id);
        existing.setNombre(student.getNombre());
        existing.setApellidoP(student.getApellidoP());
        existing.setApellidoM(student.getApellidoM());
        existing.setCursoId(student.getCursoId());
        Student updated = studentService.save(existing);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        // Eliminación idempotente: si no existe, tu service debería decidir si lanza o ignora
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}