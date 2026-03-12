package com.labvisitor.model;


public class MudancaAssentoEvent {

    private final int numeroAssento;
    private final StatusAssento novoStatus;

    public MudancaAssentoEvent(int numeroAssento, StatusAssento novoStatus) {
        this.numeroAssento = numeroAssento;
        this.novoStatus = novoStatus;
    }

    public int getNumeroAssento() {
        return numeroAssento;
    }

    public StatusAssento getNovoStatus() {
        return novoStatus;
    }
}