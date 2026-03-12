package com.labvisitor;

import com.labvisitor.controller.GuicheController;
import com.labvisitor.model.Onibus;
import com.labvisitor.view.PainelCentral;
import com.labvisitor.view.Quiosque;

public class Main {

    public static void main(String[] args) {

        Onibus onibus = new Onibus(10);

        PainelCentral painel = new PainelCentral(10);
        Quiosque quiosque = new Quiosque(10);

        onibus.addListener(painel);
        onibus.addListener(quiosque);

        GuicheController guiche = new GuicheController(onibus);

        System.out.println("SISTEMA:");

        System.out.println("\nCliente reservando assento 3");
        guiche.reservarAssento(3);

        System.out.println("\nCliente comprando assento 3");
        guiche.comprarAssento(3);

        System.out.println("\nCliente reservando assento 7");
        guiche.reservarAssento(7);

        System.out.println("\nCliente liberando assento 7");
        guiche.liberarAssento(7);

        System.out.println("\nCliente comprando assento 5");
        guiche.comprarAssento(5);
    }
}