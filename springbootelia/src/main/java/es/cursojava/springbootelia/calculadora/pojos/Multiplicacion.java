package es.cursojava.springbootelia.calculadora.pojos;

import org.springframework.stereotype.Component;

@Component("multiply")
public class Multiplicacion implements Operacion{

	@Override
	public double calcular(double a, double b) {
		return a*b;
	}

	@Override
	public String getSimbolo() {
		
		return "*";
	}

}


