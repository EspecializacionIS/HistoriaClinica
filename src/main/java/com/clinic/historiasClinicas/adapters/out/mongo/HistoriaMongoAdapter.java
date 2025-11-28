package com.clinic.historiasClinicas.adapters.out.mongo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.clinic.historiasClinicas.adapters.out.HistoriaRepositoryPort;
import com.clinic.historiasClinicas.domain.model.HistoriaClinica;

@Component
public class HistoriaMongoAdapter implements HistoriaRepositoryPort {
	
	private final SpringDataHistoriaRepository repository;

    public HistoriaMongoAdapter(SpringDataHistoriaRepository repository) {
        this.repository = repository;
    }

    private HistoriaClinica toDomain(MongoHistoriaDocument d) {
        return new HistoriaClinica(
                d.getId(),
                d.getPacienteCedula(),
                d.getFechaAtencion(),
                d.getMedicoCedula(),
                d.getContenido()
        );
    }

    private MongoHistoriaDocument toDocument(HistoriaClinica h) {
        return new MongoHistoriaDocument(
                h.getId(),
                h.getPacienteCedula(),
                h.getFechaAtencion(),
                h.getMedicoCedula(),
                h.getContenido()
        );
    }

    @Override
    public HistoriaClinica save(HistoriaClinica historia) {
        MongoHistoriaDocument saved = repository.save(toDocument(historia));
        return toDomain(saved);
    }

    @Override
    public Optional<HistoriaClinica> findById(String id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public List<HistoriaClinica> findByPacienteCedula(String cedula) {
        return repository.findByPacienteCedula(cedula)
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<HistoriaClinica> findByPacienteCedulaAndFecha(String cedula, String fechaIso) {
        try {
            LocalDate fecha = LocalDate.parse(fechaIso);
            return repository.findByPacienteCedulaAndFechaAtencion(cedula, fecha)
                    .stream()
                    .map(this::toDomain)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            return List.of();
        }
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

}
