package es.cursojava.springbootelia.carreracaballos.pojos;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Caballo {
 
	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id;
	private String nombre;
	private double peso;
	private double velocidad;
	private int experiencia;
//	Jinete jinete;
	private double metrosRecorridos;
public Caballo(String nombre, double peso, double velocidad, int experiencia) {
	super();
	this.nombre = nombre;
	this.peso = peso;
	this.velocidad = velocidad;
	this.experiencia = experiencia;
}
	
	
}
