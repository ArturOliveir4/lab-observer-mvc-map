package com.labvisitor.controller;

import com.labvisitor.model.Onibus;
import com.labvisitor.model.StatusAssento;

public class GuicheController {

    private final Onibus onibus;

    public GuicheController(Onibus onibus) {
        this.onibus = onibus;
    }

    public void reservarAssento(int numero) {
        onibus.alterarStatusAssento(numero, StatusAssento.RESERVADO);
    }

    public void comprarAssento(int numero) {
        onibus.alterarStatusAssento(numero, StatusAssento.INDISPONIVEL);
    }

    public void liberarAssento(int numero) {
        onibus.alterarStatusAssento(numero, StatusAssento.DISPONIVEL);
    }
}