package com.labvisitor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.labvisitor.controller.GuicheController;
import com.labvisitor.model.Onibus;
import com.labvisitor.model.StatusAssento;

public class GuicheControllerTest {

    @Test
    void deveReservarAssentoViaController() {

        Onibus onibus = new Onibus(10);
        GuicheController controller = new GuicheController(onibus);

        controller.reservarAssento(4);

        assertEquals(StatusAssento.RESERVADO, onibus.getAssentos().get(3).getStatus());
    }

    @Test
    void deveComprarAssentoViaController() {

        Onibus onibus = new Onibus(10);
        GuicheController controller = new GuicheController(onibus);

        controller.comprarAssento(6);

        assertEquals(StatusAssento.INDISPONIVEL, onibus.getAssentos().get(5).getStatus());
    }

    @Test
    void deveLiberarAssentoViaController() {

        Onibus onibus = new Onibus(10);
        GuicheController controller = new GuicheController(onibus);

        controller.reservarAssento(2);
        controller.liberarAssento(2);

        assertEquals(StatusAssento.DISPONIVEL, onibus.getAssentos().get(1).getStatus());
    }
}