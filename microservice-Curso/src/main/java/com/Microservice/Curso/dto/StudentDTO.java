package com.Microservice.Curso.dto;

import lombok.Data;// Lombok: genera getters/setters, equals, hashCode y toString automáticamente

/**
 * Representa los datos básicos de un estudiante que viajan entre microservicios.
 * Se usa típicamente para (de)serializar JSON en llamadas HTTP (por ejemplo, con Feign).
 */
@Data
public class StudentDTO {
    private Long id;
    private String nombre;
    private String apellidoP;
    private String apellidoM;
}