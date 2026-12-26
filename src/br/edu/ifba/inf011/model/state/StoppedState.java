package br.edu.ifba.inf011.model.state;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.Storage;

public class StoppedState implements StateVirtualMachine {
    private VirtualComputer virtualComputer;

    public StoppedState(VirtualComputer virtualComputer) {
        this.virtualComputer = virtualComputer;
    }

    @Override
    public void start() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Reiniciando instância a partir do estado STOPPED...");
        this.virtualComputer.getMemoria().allocate();
        virtualComputer.getCpu().start();
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: STOPPED -> RUNNING.");
        virtualComputer.setStatus(new RunningState(virtualComputer));
    }

    @Override
    public void stop() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] A instância já está parada (STOPPED). Nenhuma ação executada.");
    }

    @Override
    public void terminate() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Removendo discos persistentes e destruindo instância permanentemente.");
        virtualComputer.removerDiscos();
        virtualComputer.setStatus(new TerminatedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: STOPPED -> TERMINATED.");

    }

    @Override
    public void anexarDisco(Storage disco) {
        disco.attach();
        virtualComputer.addDisco(disco);
        virtualComputer.echo("[VM " + virtualComputer.getId() + "] Volume anexado com sucesso à instância em STOPPED. Total de discos: " + virtualComputer.getDiscos().size());
    }

    @Override
    public double calcularCustoHora() {
        return virtualComputer.getCustoStorage();
    }

    @Override
    public void suspend() {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Operação negada: só é possível hibernar (suspend) uma instância em RUNNING (estado atual: STOPPED).");
    }
    @Override
    public StatusVirtualMachine getStatus() {
        return StatusVirtualMachine.STOPPED;
    }
}
