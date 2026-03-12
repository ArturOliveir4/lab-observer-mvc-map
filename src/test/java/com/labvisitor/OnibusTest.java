package com.labvisitor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.labvisitor.model.Onibus;
import com.labvisitor.model.StatusAssento;

public class OnibusTest {

    @Test
    void deveAlterarStatusDoAssentoParaReservado() {

        Onibus onibus = new Onibus(10);

        onibus.alterarStatusAssento(3, StatusAssento.RESERVADO);

        assertEquals(StatusAssento.RESERVADO, onibus.getAssentos().get(2).getStatus());
    }

    @Test
    void deveAlterarStatusDoAssentoParaIndisponivel() {

        Onibus onibus = new Onibus(10);

        onibus.alterarStatusAssento(5, StatusAssento.INDISPONIVEL);

        assertEquals(StatusAssento.INDISPONIVEL, onibus.getAssentos().get(4).getStatus());
    }

    @Test
    void deveAlterarStatusDoAssentoParaDisponivel() {

        Onibus onibus = new Onibus(10);

        onibus.alterarStatusAssento(2, StatusAssento.RESERVADO);
        onibus.alterarStatusAssento(2, StatusAssento.DISPONIVEL);

        assertEquals(StatusAssento.DISPONIVEL, onibus.getAssentos().get(1).getStatus());
    }
}