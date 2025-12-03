package com.Microservice.Curso.client;
//interfaz de cliente para que el microservicio curso consuma el end-point de msvc students

import com.Microservice.Curso.dto.StudentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "msvc-students" , url = "localhost:8090")
public interface StudentsClient  {

    @GetMapping("/student/search-my.curso/{idcurso}")
    List<StudentDTO> findAllStudentByCurso(@PathVariable Long idCurso);
}