package com.meditrack.meditrack_service.service;

import com.meditrack.meditrack_service.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class AppointmentService {

    // Cambiamos List.of() por unmodifiableList(Arrays.asList()) para máxima compatibilidad de compilador
    private final List<Appointment> db = Arrays.asList(
            new Appointment("A1", "Ricardo Gomez", "Cardiología", 120.0, Collections.unmodifiableList(Arrays.asList("ricardo@mail.com"))),
            new Appointment("A2", "Jennifer Loor", "Pediatría", 80.0, Collections.unmodifiableList(Arrays.asList("jennifer@mail.com"))),
            new Appointment("A3", "Luis Romero", "Traumatología", 0.0, Collections.unmodifiableList(Arrays.asList("luis@mail.com"))),
            new Appointment("A4", "Mariuxi Rodriguez", "Dermatología", 95.0, Collections.emptyList()),
            new Appointment("A5", "Elena Pinargote", "Ginecología", 110.0, Collections.unmodifiableList(Arrays.asList("elena@mail.com")))
    );

    public Flux<Appointment> getValidAppointments() {
        return Flux.fromIterable(db)
                /*
                   JUSTIFICACIÓN FILTER: Se utiliza para evaluar la regla de negocio sin bloquear el hilo.
                   Filtra las citas cuyo costo sea mayor a cero y que contengan al menos un email de notificación.
                */
                .filter(app -> app.getCostUsd() > 0 && !app.getNotifyEmails().isEmpty())
                /*
                   JUSTIFICACIÓN MAP: Transforma cada objeto Appointment emitido por el flujo.
                   En este caso, convierte la cadena de texto de la especialidad médica a MAYÚSCULAS.
                */
                .map(app -> new Appointment(app.getId(), app.getPatientName(), app.getSpecialty().toUpperCase(), app.getCostUsd(), app.getNotifyEmails()))
                /*
                   JUSTIFICACIÓN DEFAULT IF EMPTY: Provee un valor de respaldo por defecto en caso de que
                   el filtro descarte todas las citas y el flujo termine completamente vacío.
                */
                .defaultIfEmpty(new Appointment("EMPTY", "N/A", "N/A", 0.0, Collections.emptyList()));
    }

    public Mono<Appointment> findById(String id) {
        return Flux.fromIterable(db)
                .filter(app -> app.getId().equalsIgnoreCase(id))
                .next()
                /*
                   JUSTIFICACIÓN SWITCH IF EMPTY: Si el filtro o .next() no encuentran ninguna coincidencia,
                   en lugar de retornar un flujo vacío exitoso, intercepta el vacío y lanza un error reactivo
                   manejado sin llamadas bloqueantes.
                */
                .switchIfEmpty(Mono.error(new RuntimeException("Cita no encontrada con el ID: " + id)));
    }
}