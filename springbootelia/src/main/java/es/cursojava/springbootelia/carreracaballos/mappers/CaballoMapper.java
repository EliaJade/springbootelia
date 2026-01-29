package es.cursojava.springbootelia.carreracaballos.mappers;

import org.springframework.stereotype.Component;

import es.cursojava.springbootelia.carreracaballos.dtos.caballo.CaballoRequestDTO;
import es.cursojava.springbootelia.carreracaballos.dtos.caballo.CaballoResponseDTO;
import es.cursojava.springbootelia.carreracaballos.pojos.Caballo;
import es.cursojava.springbootelia.carreracaballos.service.CaballoService;

@Component
public class CaballoMapper {

	public CaballoResponseDTO toDTO (Caballo caballo) {
		CaballoResponseDTO response = new CaballoResponseDTO(caballo.getNombre());
		return response;
		
		
	}
	
	public Caballo toEntity(CaballoRequestDTO dto) {
		Caballo caballoAleatorio =  CaballoService.crearCaballoAleatorio();
		Caballo caballo = new Caballo(dto.name(), caballoAleatorio.getPeso(), caballoAleatorio.getVelocidad(), caballoAleatorio.getExperiencia());
		return caballo;
	}
}
