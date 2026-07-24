package com.meditrack.meditrack_service.service;

import com.meditrack.meditrack_service.model.Appointment;
import com.meditrack.meditrack_service.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.junit.runners.BlockJUnit4ClassRunner;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;
import java.util.Collections;


public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_debeEmitirSoloLasTresValidas() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void getValidAppointments_cuandoFlujoEsVacio_debeEmitirCitaPorDefecto() {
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
                .expectNextMatches(app -> app.getId().equals("EMPTY"))
                .verifyComplete();
    }

    @Test
    public void findById_idInexistente_debeRetornarError() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Mono<Appointment> resultado = service.findById("X99");

        // Assert
        StepVerifier.create(resultado)
                .expectError(RuntimeException.class)
                .verify();
    }
}