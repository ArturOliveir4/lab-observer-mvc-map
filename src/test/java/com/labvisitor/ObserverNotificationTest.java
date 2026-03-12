package com.labvisitor;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.labvisitor.model.AssentoListener;
import com.labvisitor.model.MudancaAssentoEvent;
import com.labvisitor.model.Onibus;
import com.labvisitor.model.StatusAssento;

public class ObserverNotificationTest {

    private boolean notificacaoRecebida = false;

    class ListenerTeste implements AssentoListener {

        @Override
        public void update(MudancaAssentoEvent event) {
            notificacaoRecebida = true;
        }
    }

    @Test
    void deveNotificarObserversQuandoAssentoMudar() {

        Onibus onibus = new Onibus(10);

        ListenerTeste listener = new ListenerTeste();

        onibus.addListener(listener);

        onibus.alterarStatusAssento(1, StatusAssento.RESERVADO);

        assertTrue(notificacaoRecebida);
    }
}
