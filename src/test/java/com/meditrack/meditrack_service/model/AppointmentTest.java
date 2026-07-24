package com.meditrack.meditrack_service.model;

import org.junit.jupiter.api.Test; // JUnit 5 Estándar
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Importaciones estáticas correctas de las aserciones nativas de JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class AppointmentTest {

    @Test
    void getters_valoresValidos_debenRetornarMismosValores() {
        // Arrange
        String id = "A1";
        String name = "Ricardo";
        String spec = "Cardio";
        Double cost = 100.0;
        List<String> emails = Arrays.asList("test@test.com");

        // Act
        Appointment app = new Appointment(id, name, spec, cost, emails);

        // Assert
        assertEquals(id, app.getId());
        assertEquals(name, app.getPatientName());
        assertEquals(spec, app.getSpecialty());
        assertEquals(cost, app.getCostUsd());
        assertEquals(emails, app.getNotifyEmails());
    }

    @Test
    void constructorYGetter_listaExternaModificada_noDebeModificarEntidad() {
        // Arrange
        List<String> listaModificable = new ArrayList<>();
        listaModificable.add("original@mail.com");
        Appointment app = new Appointment("A1", "Pedro", "Pediatría", 50.0, listaModificable);

        // Act
        listaModificable.add("intruso@mail.com"); // Modificación post-construcción

        // Assert
        // 1. La inmutabilidad del constructor asegura el aislamiento del tamaño interno
        assertEquals(1, app.getNotifyEmails().size());

        // 2. La copia defensiva bidireccional garantiza que la referencia devuelta es físicamente ajena
        assertNotSame(listaModificable, app.getNotifyEmails());
    }
}