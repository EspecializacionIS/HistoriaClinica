package com.clinic.historiasClinicas.adapters.in.rest;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinic.historiasClinicas.application.service.HistoriaService;
import com.clinic.historiasClinicas.domain.model.HistoriaClinica;
import com.clinic.historiasClinicas.dto.HistoriaRequest;
import com.clinic.historiasClinicas.dto.HistoriaResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/historias")
public class HistoriaController {
	
	private final HistoriaService service;

    public HistoriaController(HistoriaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<HistoriaResponse> crear(@Valid @RequestBody HistoriaRequest req) {

        HistoriaClinica domain = new HistoriaClinica(
                null,
                req.getPacienteCedula(),
                req.getFechaAtencion(),
                req.getMedicoCedula(),
                req.getContenido()
        );

        HistoriaClinica saved = service.crearHistoria(domain);

        HistoriaResponse resp = toResponse(saved);

        return ResponseEntity.created(URI.create("/api/historias/" + resp.getId())).body(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoriaResponse> obtenerPorId(@PathVariable String id) {
        return service.obtenerPorId(id)
                .map(h -> ResponseEntity.ok(toResponse(h)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/paciente/{cedula}")
    public ResponseEntity<List<HistoriaResponse>> obtenerPorPaciente(@PathVariable String cedula) {

        List<HistoriaResponse> resp = service.obtenerPorPaciente(cedula)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resp);
    }

    @GetMapping("/paciente/{cedula}/fecha/{fechaIso}")
    public ResponseEntity<List<HistoriaResponse>> obtenerPorPacienteYFecha(
            @PathVariable String cedula,
            @PathVariable String fechaIso) {

        List<HistoriaResponse> resp = service.obtenerPorPacienteYFecha(cedula, fechaIso)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private HistoriaResponse toResponse(HistoriaClinica h) {
        return new HistoriaResponse(
                h.getId(),
                h.getPacienteCedula(),
                h.getFechaAtencion(),
                h.getMedicoCedula(),
                h.getContenido()
        );
    }

}
