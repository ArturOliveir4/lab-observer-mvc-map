package com.labvisitor.view;

import com.labvisitor.model.AssentoListener;
import com.labvisitor.model.MudancaAssentoEvent;
import com.labvisitor.model.StatusAssento;

public class PainelCentral implements AssentoListener {

    private final StatusAssento[] estadoAssentos;

    public PainelCentral(int quantidadeAssentos) {
        estadoAssentos = new StatusAssento[quantidadeAssentos];

        for (int i = 0; i < quantidadeAssentos; i++) {
            estadoAssentos[i] = StatusAssento.DISPONIVEL;
        }
    }

    @Override
    public void update(MudancaAssentoEvent event) {

        int numero = event.getNumeroAssento();
        estadoAssentos[numero - 1] = event.getNovoStatus();

        mostrarPainel();
    }

    private void mostrarPainel() {

        System.out.println("PAINEL CENTRAL:");

        for (int i = 0; i < estadoAssentos.length; i++) {

            StatusAssento status = estadoAssentos[i];

            switch (status) {
                case DISPONIVEL->
                    System.out.println("Assento " + (i + 1) + " - 🟢 VERDE 🟢");

                case RESERVADO->
                    System.out.println("Assento " + (i + 1) + " - 🟡 AMARELO 🟡");

                case INDISPONIVEL->
                    System.out.println("Assento " + (i + 1) + " - 🔴 VERMELHO 🔴");

                default -> {}
            }
        }

        System.out.println();
    }
}