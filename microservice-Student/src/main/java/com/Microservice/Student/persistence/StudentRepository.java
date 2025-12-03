package com.Microservice.Student.persistence;

import com.Microservice.Student.Entity.Student;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends CrudRepository<Student, Long> {
    // Consulta derivada por nombre de método:
    // Spring Data genera el SQL automáticamente buscando por el campo cursoId.
    List<Student> findAllByCursoId(Long cursoId);
}
