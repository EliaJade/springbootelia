package es.cursojava.springbootelia.calculadora.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import es.cursojava.springbootelia.calculadora.pojos.dtos.CalculadoraDTO;
import es.cursojava.springbootelia.calculadora.service.CalculadoraService2;
import jakarta.servlet.http.HttpServletRequest;

	

@Controller
public class CalculadoraController {
	
	private final CalculadoraService2 service;
	
	
//	@GetMapping("/")
//	public String welcome() {
//		System.out.println("entered welcome method");
//		return "formularioAlumno";
//		}
	
	@PostMapping("/calculadoraCorregido")
	public String calcula(Model model, HttpServletRequest req) {
		String op = req.getParameter("operacion"); //recoge los parametros del request
		int num1 = Integer.parseInt(req.getParameter("num1"));
		int num2 = Integer.parseInt(req.getParameter("num2"));
		System.out.println("Operacion: " + op);
		System.out.println("Num1: " + num1);

		System.out.println("Num1: " + num2);
		CalculadoraDTO dto = new CalculadoraDTO(num1, num2, op);
		double resultado = service.calcular(dto);
		 model.addAttribute("resultado", resultado);
		return "calculado";
	}

	public CalculadoraController(CalculadoraService2 service) {
		super();
		this.service = service;
	}
	
}
