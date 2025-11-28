package com.clinic.historiasClinicas.adapters.out.mongo;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "historias")
@CompoundIndex(name = "paciente_fecha_idx", def = "{'pacienteCedula': 1, 'fechaAtencion': 1}")
public class MongoHistoriaDocument {
	
	@Id
    private String id;
    private String pacienteCedula;
    private LocalDate fechaAtencion;
    private String medicoCedula;
    private Map<String, Object> contenido;
	
    public MongoHistoriaDocument() {
    	
    	
    	
	}

	public MongoHistoriaDocument(String id, String pacienteCedula, LocalDate fechaAtencion, String medicoCedula,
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
