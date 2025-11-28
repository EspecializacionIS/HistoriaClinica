package com.clinic.historiasClinicas.dto;

import java.time.LocalDate;
import java.util.Map;

public class HistoriaResponse {
	
	private String id;
    private String pacienteCedula;
    private LocalDate fechaAtencion;
    private String medicoCedula;
    private Map<String, Object> contenido;
    
	public HistoriaResponse(String id, String pacienteCedula, LocalDate fechaAtencion, String medicoCedula,
			Map<String, Object> contenido) {
		
		this.id = id;
		this.pacienteCedula = pacienteCedula;
		this.fechaAtencion = fechaAtencion;
		this.medicoCedula = medicoCedula;
		this.contenido = contenido;
		
	}

	public String getId() {
		return id;
	}

	public String getPacienteCedula() {
		return pacienteCedula;
	}

	public LocalDate getFechaAtencion() {
		return fechaAtencion;
	}

	public String getMedicoCedula() {
		return medicoCedula;
	}

	public Map<String, Object> getContenido() {
		return contenido;
	}

}
