package es.cursojava.springbootelia.escuela.pojos;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class Estudiante {
	
	String nombre;
	String email;
	int edad;
	Curso curso;
	
	
}
