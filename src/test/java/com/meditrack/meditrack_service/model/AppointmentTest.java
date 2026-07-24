package com.meditrack.meditrack_service.model;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.junit.runners.BlockJUnit4ClassRunner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;


public class AppointmentTest {

    @Test
    public void getters_valoresValidos_debenRetornarMismosValores() {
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
    public void constructorYGetter_listaExternaModificada_noDebeModificarEntidad() {
        // Arrange
        List<String> listaModificable = new ArrayList<>();
        listaModificable.add("original@mail.com");
        Appointment app = new Appointment("A1", "Pedro", "Pediatría", 50.0, listaModificable);

        // Act
        listaModificable.add("intruso@mail.com"); // Modificamos la lista externa original

        // Assert
        // El tamaño interno no debe verse afectado por el cambio externo (Copia defensiva del constructor)
        assertEquals(1, app.getNotifyEmails().size());

        // El getter debe devolver una referencia distinta (Copia defensiva o Unmodifiable)
        assertNotSame(listaModificable, app.getNotifyEmails());
    }
}