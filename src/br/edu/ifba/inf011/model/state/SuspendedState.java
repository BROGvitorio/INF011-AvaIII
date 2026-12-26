package br.edu.ifba.inf011.model.state;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.Storage;

public class SuspendedState implements StateVirtualMachine {
    private VirtualComputer virtualComputer;

    public SuspendedState(VirtualComputer virtualComputer) {
        this.virtualComputer = virtualComputer;
    }

    @Override
    public void start() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Restaurando imagem da RAM e retomando execução a partir da hibernação...");
        virtualComputer.getCpu().start();
        virtualComputer.setStatus(new RunningState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "]Transição: SUSPENDED -> RUNNING.");
    }

    @Override
    public void stop() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Desligando instância. Descartando Snapshot.");
        virtualComputer.setStatus(new StoppedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "]Transição: SUSPENDED -> STOPPED.");
    }

    @Override
    public void terminate() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Descartando Snapshot e destruindo instância permanentemente.");
        virtualComputer.removerDiscos();
        virtualComputer.setStatus(new TerminatedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "]Transição: SUSPENDED -> TERMINATED.");
    }

    @Override
    public void anexarDisco(Storage disco) {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Operação negada: anexarDisco() só é permitido quando a instância está em STOPPED (estado atual: SUSPENDED).");
    }

    @Override
    public double calcularCustoHora() {
        return virtualComputer.getMemoria().getRamGb() * 0.0005 + virtualComputer.getCustoStorage();
    }

    @Override
    public void suspend() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] A instância já está em hibernação (SUSPENDED). Nenhuma ação executada.");
    }
    @Override
    public StatusVirtualMachine getStatus() {
        return StatusVirtualMachine.SUSPENDED;
    }
}
