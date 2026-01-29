package es.cursojava.springbootelia.carreracaballos.service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import es.cursojava.springbootelia.carreracaballos.dtos.caballo.CaballoRequestDTO;
import es.cursojava.springbootelia.carreracaballos.dtos.caballo.CaballoResponseDTO;
import es.cursojava.springbootelia.carreracaballos.mappers.CaballoMapper;
import es.cursojava.springbootelia.carreracaballos.pojos.Caballo;
import es.cursojava.springbootelia.carreracaballos.repositories.CaballoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CaballoService {
	
	private final CaballoRepository caballoRepo;
	private final CaballoMapper caballoMapper;

	
	
	public List<CaballoResponseDTO> findAllCaballos(){
		List<Caballo> caballos = caballoRepo.findAll();
		List<CaballoResponseDTO> caballosResponse = caballos
				.stream().map(caballoMapper::toDTO)
				.collect(Collectors.toList());
		return caballosResponse;
	}
	
	public CaballoResponseDTO createCaballo(CaballoRequestDTO dto) {
		if(dto.name().isBlank()) {
			throw new IllegalArgumentException("El caballo debe tener un nombre");
		}
		Caballo caballo = caballoMapper.toEntity(dto);
		caballoRepo.save(caballo);
		return caballoMapper.toDTO(caballo);
	}
	
	
	public double aplicarAvance(Caballo caballo, double metros) {
		double metrosRecorridos= caballo.getMetrosRecorridos();
		return metrosRecorridos += metros; //might be more complicated than this
	}
	
	public double calcularAvanceTurno(Caballo caballo) {
		int baseAleatoria= (int) (Math.random()*10)+1;
//		if (baseAleatoria >10) {
//			baseAleatoria= baseAleatoria-1;
//		}
		System.out.println(caballo.getVelocidad() );
		System.out.println(caballo.getExperiencia() );
		System.out.println(caballo.getPeso() );
		double avanceTurno = (baseAleatoria*caballo.getVelocidad() + caballo.getExperiencia()) - caballo.getPeso()/2;
		if(avanceTurno<0) {
			avanceTurno = 0;
		}
//		Log.info("El caballo "+ getNombre() + " ha avanzado +" + avanceTurno + "m");
		return avanceTurno ;
	}
	public Caballo iniciar() {
		List<Caballo> caballos = caballoRepo.findAll();
		Caballo caballoGanador = null;
		double distanciaObjetivo = 100;
		boolean ganador = false;
		int contadorTurno = 1;
		for (Caballo caballo : caballos) {
			caballo.setMetrosRecorridos(0);
		}
			while (ganador==false) {
			System.out.println("Turno " + contadorTurno + ";" );
			for (Caballo caballo : caballos) {
//				Jinete jinete = caballo.getJinete();
				double distanciaRecorrido = calcularAvanceTurno(caballo); //this might not work
				aplicarAvance(caballo, distanciaRecorrido);
				
//				System.out.println("El jinete" + jinete.getNombre() + " con su caballo " + caballo.getNombre() +" han avanzado un total de " + caballo.getMetrosRecorridos() + "m de los " + distanciaObjetivo + "m de la carrera"); 
			
				if (caballo.getMetrosRecorridos()>=distanciaObjetivo) {
//					Log.debug("Ha entrado en el if de ganador cambiandolo a true");
					ganador = true;
					caballoGanador=caballo;

					if(caballoGanador!=null) {
						if (caballo== caballoGanador) {
							System.out.println(caballo.getExperiencia());
							caballo.setExperiencia(caballo.getExperiencia()+1);
							System.out.println(caballo.getExperiencia());
						}
					}
					System.out.println("El caballo " + caballoGanador.getNombre() + " ha ganado");
					// falta poner aqui el metodo de decir el ganador o sino el dialogo
					break;
				}
				
			}
			contadorTurno++;
		
		}


		return caballoGanador;
	}
	
	
	
	public static Caballo crearCaballoAleatorio(/*, Jinete j*/) {
		double peso= (int) (Math.random()*100)+100;
//		Log.debug(nombreBase+": Peso:" + peso);
		if (peso>200) {
			peso=200;

//			Log.debug(nombreBase+ ": Peso nuevo:" + peso);
		}
		
		double velocidad= (int) (Math.random()*10)+20;

//		Log.debug(nombreBase+": Velocidad:" + velocidad);
		if (velocidad>50) {
			velocidad=50;
//			Log.debug(nombreBase+": Velocidad nueva:" + velocidad);
		}
		
		int experiencia= (int) (Math.random()*10)+1;

//		Log.debug(nombreBase+": Experiencia:" + experiencia);
		if (experiencia>50) {
			experiencia=50;
//			Log.debug(nombreBase+": Experiencia nueva:" + experiencia);
		}
		Caballo caballoRandom= new Caballo (null, peso, velocidad,  experiencia );
		return caballoRandom;
	}
	
}
