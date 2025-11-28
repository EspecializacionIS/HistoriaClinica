package com.clinic.historiasClinicas.domain.model;

import java.time.LocalDate;
import java.util.Map;

public class HistoriaClinica {
	
	private String id;
    private String pacienteCedula;
    private LocalDate fechaAtencion;
    private String medicoCedula;
    private Map<String, Object> contenido;
	
    public HistoriaClinica() {
    	
    	
    	
	}

	public HistoriaClinica(String id, String pacienteCedula, LocalDate fechaAtencion, String medicoCedula,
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

	public void setId(String id) {
		this.id = id;
	}

	public String getPacienteCedula() {
		return pacienteCedula;
	}

	public void setPacienteCedula(String pacienteCedula) {
		this.pacienteCedula = pacienteCedula;
	}

	public LocalDate getFechaAtencion() {
		return fechaAtencion;
	}

	public void setFechaAtencion(LocalDate fechaAtencion) {
		this.fechaAtencion = fechaAtencion;
	}

	public String getMedicoCedula() {
		return medicoCedula;
	}

	public void setMedicoCedula(String medicoCedula) {
		this.medicoCedula = medicoCedula;
	}

	public Map<String, Object> getContenido() {
		return contenido;
	}

	public void setContenido(Map<String, Object> contenido) {
		this.contenido = contenido;
	}
}
