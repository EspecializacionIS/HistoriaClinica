package com.clinic.historiasClinicas.adapters.out;

import java.util.List;
import java.util.Optional;

import com.clinic.historiasClinicas.domain.model.HistoriaClinica;

public interface HistoriaRepositoryPort {
	
	HistoriaClinica save(HistoriaClinica historia);

    Optional<HistoriaClinica> findById(String id);

    List<HistoriaClinica> findByPacienteCedula(String cedula);

    List<HistoriaClinica> findByPacienteCedulaAndFecha(String cedula, String fechaIso);

    void deleteById(String id);

}
