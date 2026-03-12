package com.labvisitor.view;

import com.labvisitor.model.AssentoListener;
import com.labvisitor.model.MudancaAssentoEvent;
import com.labvisitor.model.StatusAssento;

public class Quiosque implements AssentoListener {

    private final StatusAssento[] estadoAssentos;

    public Quiosque(int quantidadeAssentos) {
        estadoAssentos = new StatusAssento[quantidadeAssentos];

        for (int i = 0; i < quantidadeAssentos; i++) {
            estadoAssentos[i] = StatusAssento.DISPONIVEL;
        }
    }

    @Override
    public void update(MudancaAssentoEvent event) {

        int numero = event.getNumeroAssento();
        estadoAssentos[numero - 1] = event.getNovoStatus();

        mostrarLista();
    }

    private void mostrarLista() {

        System.out.println("=== QUIOSQUE ===");

        for (int i = 0; i < estadoAssentos.length; i++) {
            System.out.println("Assento " + (i + 1) + " - " + estadoAssentos[i]);
        }

        System.out.println();
    }
}