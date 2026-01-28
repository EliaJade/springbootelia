package es.cursojava.springbootelia.escuela.mapping;

import org.springframework.stereotype.Component;

import es.cursojava.springbootelia.escuela.pojos.Estudiante;
import es.cursojava.springbootelia.escuela.pojos.dto.EstudianteRequestDTO;
import es.cursojava.springbootelia.escuela.pojos.dto.EstudianteResponseDTO;
import es.cursojava.springbootelia.escuela.service.EstudianteService;

@Component
public class EstudianteMapper {
	
	public Estudiante toEntity(EstudianteRequestDTO dto, Integer edad) {
		
		Estudiante estudiante = new Estudiante(dto.name(), dto.email(), edad, dto.curso()); 
		return estudiante;
		
	}
	
	public EstudianteResponseDTO toDTOResponse(Estudiante estudiante) {
		EstudianteResponseDTO dto = new EstudianteResponseDTO(estudiante.getNombre(), estudiante.getEmail(), estudiante.getEdad(), estudiante.getCurso());
		return dto;
		
	}
	
}
