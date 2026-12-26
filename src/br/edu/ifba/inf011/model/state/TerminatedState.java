package br.edu.ifba.inf011.model.state;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.Storage;

public class TerminatedState implements StateVirtualMachine {
    private VirtualComputer virtualComputer;
    public TerminatedState(VirtualComputer virtualComputer){
        this.virtualComputer = virtualComputer;
    }

    @Override
    public void start() {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Erro fatal: não é possível iniciar uma instância destruída (TERMINATED).");
    }

    @Override
    public void stop() {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Erro fatal: não é possível desligar uma instância já destruída (TERMINATED).");
    }

    @Override
    public void terminate() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Aviso: a instância já se encontra destruída (TERMINATED).");
    }

    @Override
    public void anexarDisco(Storage disco) {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Erro fatal: não é possível anexar disco a uma instância destruída (TERMINATED).");
    }

    @Override
    public double calcularCustoHora() {
        return 0.0;
    }

    @Override
    public void suspend() {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Erro fatal: não é possível hibernar uma instância destruída (TERMINATED).");
    }
    @Override
    public StatusVirtualMachine getStatus() {
        return StatusVirtualMachine.TERMINATED;
    }
}
