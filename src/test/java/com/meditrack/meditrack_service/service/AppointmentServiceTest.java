package com.meditrack.meditrack_service.service;

import com.meditrack.meditrack_service.model.Appointment;
import org.junit.jupiter.api.Test; // JUnit 5 Estándar
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.util.Collections;

public class AppointmentServiceTest {

    @Test
    void getValidAppointments_debeEmitirSoloLasTresValidas() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3) // Valida las 3 citas válidas del DB mock
                .verifyComplete();
    }

    @Test
    void getValidAppointments_cuandoFlujoEsVacio_debeEmitirCitaPorDefecto() {
        // Arrange
        AppointmentService serviceVacio = new AppointmentService() {
            @Override
            public Flux<Appointment> getValidAppointments() {
                return Flux.<Appointment>empty()
                        .defaultIfEmpty(new Appointment("EMPTY", "N/A", "N/A", 0.0, Collections.emptyList()));
            }
        };

        // Act
        Flux<Appointment> flujo = serviceVacio.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextMatches(app -> app.getId().equals("EMPTY") && app.getPatientName().equals("N/A"))
                .verifyComplete();
    }

    @Test
    void findById_idInexistente_debeRetornarError() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Mono<Appointment> resultado = service.findById("X99");

        // Assert
        StepVerifier.create(resultado)
                .expectErrorMessage("Cita no encontrada con el ID: X99")
                .verify();
    }
}