package es.cursojava.springbootelia.calculadora.service;

import java.util.List;

import org.springframework.stereotype.Service;

import es.cursojava.springbootelia.calculadora.pojos.Operacion;
import es.cursojava.springbootelia.calculadora.pojos.dtos.CalculadoraDTO;


@Service
public class CalculadoraService2 {
	private List<Operacion> operaciones;

	public CalculadoraService2(List<Operacion> operaciones) {
		this.operaciones=operaciones;
	}
	
	public double calcular( CalculadoraDTO dto) {
		for(Operacion op : operaciones) {
			if(op.getSimbolo().equals(dto.operacion())) {
				return op.calcular(dto.num1(), dto.num2());
			}
		}
		throw new IllegalArgumentException("Operacion no valido");
	}
	

}
