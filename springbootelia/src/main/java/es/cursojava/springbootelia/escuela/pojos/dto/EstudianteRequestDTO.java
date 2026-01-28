package es.cursojava.springbootelia.escuela.pojos.dto;

import java.time.LocalDate;

import es.cursojava.springbootelia.escuela.pojos.Curso;

public record EstudianteRequestDTO(
		String name,
		String email,
		LocalDate fechaNacimiento, 
		Curso curso) {

}
