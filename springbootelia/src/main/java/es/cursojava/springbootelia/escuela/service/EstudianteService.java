package es.cursojava.springbootelia.escuela.service;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Service;

import es.cursojava.springbootelia.escuela.mapping.EstudianteMapper;
import es.cursojava.springbootelia.escuela.pojos.Estudiante;
import es.cursojava.springbootelia.escuela.pojos.dto.EstudianteRequestDTO;
import es.cursojava.springbootelia.escuela.pojos.dto.EstudianteResponseDTO;
import lombok.AllArgsConstructor;

@Service
public class EstudianteService {
	
	public final EstudianteMapper estudianteMapper;
	
	
	public EstudianteResponseDTO verificar(EstudianteRequestDTO dto) {
		if(dto.fechaNacimiento()==null) {
			throw new IllegalArgumentException("El alumno debe tener la edad");
			
		}
		if(dto.name().isEmpty()) {
			throw new IllegalArgumentException("El alumno debe tener un nombre");
		}
		if(dto.email().isEmpty()) {
			throw new IllegalArgumentException("El alumno debe tener un correo");
		}
		Integer edad = calcularEdad(dto);
		if(edad<18) {
			throw new IllegalArgumentException("La edad del alumno debe ser mayor de 18 años");
		}
		Estudiante estudiante = estudianteMapper.toEntity(dto, edad);
		if(estudiante.getEdad()<18) {
			throw new IllegalArgumentException("La edad del alumno debe ser mayor de 18 años");
		
		}
		
		return estudianteMapper.toDTOResponse(estudiante);
		
	}
	
	public Integer calcularEdad(EstudianteRequestDTO dto) {
		LocalDate now = LocalDate.now();
		 return Period.between(dto.fechaNacimiento(), now).getYears();
	}

	public EstudianteService(EstudianteMapper estudianteMapper) {
		super();
		this.estudianteMapper = estudianteMapper;
	}
	
}
