package es.cursojava.springbootelia.carreracaballos.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import es.cursojava.springbootelia.carreracaballos.dtos.caballo.CaballoRequestDTO;
import es.cursojava.springbootelia.carreracaballos.dtos.caballo.CaballoResponseDTO;
import es.cursojava.springbootelia.carreracaballos.pojos.Caballo;
import es.cursojava.springbootelia.carreracaballos.service.CaballoService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CarreraController {

	private final CaballoService service;
	
	@GetMapping("/")
	public String menuCarrera() {
		List<CaballoResponseDTO> caballos = service.findAllCaballos();
		if(caballos.isEmpty())
		{
			return "registrarCaballo";
		}
		else {
			return "listaCaballos";
		}
		
	}
	@GetMapping("/registrarCaballo")
	public String mostrarFormularioRegistrarCaballo() {
		return "registrarCaballo";
	}
	@PostMapping("/guardarCaballo")
	public String registrarCaballo(@ModelAttribute CaballoRequestDTO dto) {
		service.createCaballo(dto);
		System.out.println("entered guardar method");
		return "redirect:/listaCaballo";
	}
	
	@GetMapping("/listaCaballo")
	public String listarCaballo(Model model, HttpServletRequest req) {
//		String nombre = req.getParameter("nombreCaballo");
//		System.out.println(nombre);
		List<CaballoResponseDTO> caballos = service.findAllCaballos();
		model.addAttribute("caballos", caballos);
		System.out.println(caballos);
		if(caballos.isEmpty()) {
			model.addAttribute("mensaje");
		}
		return "listaCaballos";
	}
	@GetMapping("/iniciarCarrera")
	public String iniciarCarrera() {
		List<CaballoResponseDTO> caballos = service.findAllCaballos();
		Caballo ganandor =service.iniciar();
		return "redirect:/verGanador";
		}
	@GetMapping("/verGanador")
	public String mostrarCaballoGanador(Model model) {
//		model.addAttribute("ganador", ganador);
		
		return "caballoGanador";
		}
	
}
