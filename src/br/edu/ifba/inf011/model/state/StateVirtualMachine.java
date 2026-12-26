package br.edu.ifba.inf011.model.state;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.Storage;

public interface StateVirtualMachine {
    void start();
    void stop();
    void terminate();
    void anexarDisco(Storage disco);
    double calcularCustoHora();
    void suspend();
    StatusVirtualMachine getStatus();
}
