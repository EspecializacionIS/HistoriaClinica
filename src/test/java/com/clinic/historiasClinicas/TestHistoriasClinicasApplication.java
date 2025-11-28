package com.clinic.historiasClinicas;

import org.springframework.boot.SpringApplication;

public class TestHistoriasClinicasApplication {

	public static void main(String[] args) {
		SpringApplication.from(HistoriasClinicasApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
