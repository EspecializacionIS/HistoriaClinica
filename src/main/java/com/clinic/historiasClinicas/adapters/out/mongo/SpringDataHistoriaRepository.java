package com.clinic.historiasClinicas.adapters.out.mongo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataHistoriaRepository extends MongoRepository<MongoHistoriaDocument, String> {
	
	List<MongoHistoriaDocument> findByPacienteCedula(String cedula);

    List<MongoHistoriaDocument> findByPacienteCedulaAndFechaAtencion(String cedula, LocalDate fechaAtencion);

}
