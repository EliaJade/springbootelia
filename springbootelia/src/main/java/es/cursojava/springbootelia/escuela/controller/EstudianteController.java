package es.cursojava.springbootelia.escuela.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import es.cursojava.springbootelia.escuela.pojos.Curso;
import es.cursojava.springbootelia.escuela.pojos.dto.EstudianteRequestDTO;
import es.cursojava.springbootelia.escuela.service.EstudianteService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class EstudianteController {
	@Autowired
	private EstudianteService service;
	
	@PostMapping("/registrarAlumno")
	public String registrarAlumno (Model model, HttpServletRequest req) {
		String name= req.getParameter("nombre");
		String email = req.getParameter("email");

		LocalDate fechaNacimeinto = LocalDate.parse(req.getParameter("fechaNacimiento"));
		Curso curso = Curso.valueOf(req.getParameter("curso"));
		EstudianteRequestDTO dto = new EstudianteRequestDTO(name, email, fechaNacimeinto, curso);
		try{
			service.verificar(dto);
		}
		catch(IllegalArgumentException e) {
			model.addAttribute("mensajeError", "Alumno no se ha podidio registrar correctamente.\n "+ e.getMessage());
			
			return "formularioAlumno";
		}
		model.addAttribute("mensaje", "Alumno registrado correctamente!");
		return "formularioAlumno";
		
	}
}
