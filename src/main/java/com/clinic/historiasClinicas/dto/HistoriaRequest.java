package com.clinic.historiasClinicas.dto;

import java.time.LocalDate;
import java.util.Map;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class HistoriaRequest {
	
	@NotBlank
    private String pacienteCedula;

    @NotNull
    private LocalDate fechaAtencion;

    @NotBlank
    private String medicoCedula;

    @NotNull
    private Map<String, Object> contenido;

	public HistoriaRequest() {
		
		
		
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
