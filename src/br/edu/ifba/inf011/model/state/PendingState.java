package br.edu.ifba.inf011.model.state;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.Storage;

public class PendingState implements StateVirtualMachine {
    private VirtualComputer virtualComputer;

    public PendingState(VirtualComputer virtualComputer) {
        this.virtualComputer = virtualComputer;
    }

    @Override
    public void start() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Concluindo provisionamento da instância...");
        this.virtualComputer.getMemoria().allocate();
        for (Storage disco: virtualComputer.getDiscos())
            disco.attach();
        virtualComputer.getCpu().start();
        virtualComputer.setStatus(new RunningState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: PENDING -> RUNNING.");
    }

    @Override
    public void stop() {
        throw new IllegalStateException("\t[VM " + virtualComputer.getId() + "] Operação negada: não é possível desligar a instância durante o provisionamento (PENDING).");
    }

    @Override
    public void terminate() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Cancelando provisionamento e liberando recursos alocados.");
        virtualComputer.removerDiscos();
        virtualComputer.setStatus(new TerminatedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: PENDING -> TERMINATED.");
    }

    @Override
    public void anexarDisco(Storage disco) {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Operação negada: não é possível anexar disco enquanto a instância está em PENDING.");
    }

    @Override
    public double calcularCustoHora() {
        return 0.0;
    }

    @Override
    public void suspend() {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Operação negada: só é possível hibernar (suspend) uma instância em RUNNING (estado atual: PENDING).");
    }

    @Override
    public StatusVirtualMachine getStatus() {
        return StatusVirtualMachine.PENDING;
    }
}
