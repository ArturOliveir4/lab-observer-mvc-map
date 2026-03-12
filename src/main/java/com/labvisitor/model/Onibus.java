package com.labvisitor.model;

import java.util.ArrayList;
import java.util.List;


public class Onibus implements AssentoSource {

    private final List<Assento> assentos;
    private final List<AssentoListener> listeners;

    public Onibus(int quantidadeAssentos) {
        assentos = new ArrayList<>();
        listeners = new ArrayList<>();

        for (int i = 1; i <= quantidadeAssentos; i++) {
            assentos.add(new Assento(i));
        }
    }

    @Override
    public void addListener(AssentoListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(AssentoListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners(MudancaAssentoEvent event) {
        for (AssentoListener listener : listeners) {
            listener.update(event);
        }
    }

    public void alterarStatusAssento(int numero, StatusAssento status) {

        Assento assento = assentos.get(numero - 1);
        assento.setStatus(status);

        MudancaAssentoEvent event = new MudancaAssentoEvent(numero, status);

        notifyListeners(event);
    }

    public List<Assento> getAssentos() {
        return assentos;
    }

}