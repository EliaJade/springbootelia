package es.cursojava.springbootelia.escuela.pojos.dto;

import es.cursojava.springbootelia.escuela.pojos.Curso;

public record EstudianteResponseDTO (
		String name,
		String email,
		int edad, 
		Curso curso
		
		
		) {

}
