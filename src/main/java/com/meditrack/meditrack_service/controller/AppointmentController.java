package com.meditrack.meditrack_service.controller;

import com.meditrack.meditrack_service.model.Appointment;
import com.meditrack.meditrack_service.service.AppointmentService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    // Inyección por constructor impecable
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public Flux<Appointment> getAllValid() {
        return appointmentService.getValidAppointments();
    }

    @GetMapping("/{id}")
    public Mono<Appointment> getById(@PathVariable String id) {
        // Retornamos el Mono directamente. Si el pipeline emite una señal de error,
        // WebFlux la propaga de forma asíncrona hacia los manejadores globales.
        return appointmentService.findById(id);
    }
}