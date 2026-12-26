package br.edu.ifba.inf011.model.state;

import br.edu.ifba.inf011.model.StatusVirtualMachine;
import br.edu.ifba.inf011.model.Storage;

public class RunningState implements StateVirtualMachine {
    private VirtualComputer virtualComputer;

    public RunningState(VirtualComputer virtualComputer) {
        this.virtualComputer = virtualComputer;
    }

    @Override
    public void start() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Aviso: a instância já está em execução (RUNNING). Nenhuma ação executada.");
    }

    @Override
    public void stop() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Desligando instância. Liberando CPU e RAM; volumes de disco preservados.");
        virtualComputer.setStatus(new StoppedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: RUNNING -> STOPPED.");
    }

    @Override
    public void terminate() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Encerrando execução à força, desalocando CPU/RAM e destruindo volumes.");
        virtualComputer.removerDiscos();
        virtualComputer.setStatus(new TerminatedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: RUNNING -> TERMINATED.");
    }

    @Override
    public void anexarDisco(Storage disco) {
        throw new IllegalStateException("[VM " + virtualComputer.getId() + "] Operação negada: anexarDisco() só é permitido quando a instância está em STOPPED (estado atual: RUNNING).");
    }

    @Override
    public double calcularCustoHora() {
        return virtualComputer.getCustoCpu() + virtualComputer.getCustoMemoria() + virtualComputer.getCustoStorage();
    }

    @Override
    public void suspend() {
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Hibernando instância: salvando conteúdo da RAM em disco e pausando CPU.");
        virtualComputer.setStatus(new SuspendedState(virtualComputer));
        virtualComputer.echo("\t[VM " + virtualComputer.getId() + "] Transição: RUNNING -> SUSPENDED.");

    }
    @Override
    public StatusVirtualMachine getStatus() {
        return StatusVirtualMachine.RUNNING;
    }
}
