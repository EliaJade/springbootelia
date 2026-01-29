package es.cursojava.springbootelia.carreracaballos.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import es.cursojava.springbootelia.carreracaballos.pojos.Caballo;


public interface CaballoRepository extends JpaRepository<Caballo, Long>, JpaSpecificationExecutor<Caballo>{

}
