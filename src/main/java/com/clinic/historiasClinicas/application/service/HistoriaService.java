package com.clinic.historiasClinicas.application.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.clinic.historiasClinicas.adapters.out.HistoriaRepositoryPort;
import com.clinic.historiasClinicas.domain.model.HistoriaClinica;

@Service
public class HistoriaService {
	
	private final HistoriaRepositoryPort repository;

    public HistoriaService(HistoriaRepositoryPort repository) {
        this.repository = repository;
    }

    public HistoriaClinica crearHistoria(HistoriaClinica historia) {
        if (historia.getId() == null || historia.getId().isBlank()) {
            historia.setId(UUID.randomUUID().toString());
        }
        return repository.save(historia);
    }

    public Optional<HistoriaClinica> obtenerPorId(String id) {
        return repository.findById(id);
    }

    public List<HistoriaClinica> obtenerPorPaciente(String cedula) {
        return repository.findByPacienteCedula(cedula);
    }

    public List<HistoriaClinica> obtenerPorPacienteYFecha(String cedula, String fechaIso) {
        return repository.findByPacienteCedulaAndFecha(cedula, fechaIso);
    }

    public void eliminar(String id) {
        repository.deleteById(id);
    }

}
