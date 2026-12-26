package br.edu.ifba.inf011.model.state;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.edu.ifba.inf011.model.*;

public class VirtualComputer implements VirtualMachine {

	private String id;
	private StateVirtualMachine status;
	private CPU cpu;
	private Memoria memoria;
	private List<Storage> discos;
	private boolean verbose; 

	public VirtualComputer(String id, CPU cpu, Memoria memoria) {
		this(id, cpu, memoria, null);
	}

	public VirtualComputer(String id, CPU cpu, Memoria memoria, Storage discoPrincipal) {
		this(id, cpu, memoria, discoPrincipal, Boolean.TRUE);
	}
	
	public VirtualComputer(String id, CPU cpu, Memoria memoria, Storage discoPrincipal, boolean verbose) {
		this.id = id;
		this.cpu = cpu;
		this.memoria = memoria;
		this.discos = new ArrayList<Storage>();
		this.verbose = verbose;
		if (discoPrincipal != null) {
			this.discos.add(discoPrincipal);
		}
		this.status = new PendingState(this);
		this.echo("\t[VM " + this.id + "] Instância criada em estado PENDING (aguardando provisionamento).");
	}
	
	void echo(String mensagem) {
		if(this.verbose)
			System.out.println(mensagem);		
	}

	void removerDiscos(){
		this.discos.clear();
	}
	void addDisco(Storage disco){
		this.discos.add(disco);
	}

	@Override
	public void start() {
		status.start();
	}

	@Override
	public void stop() {
		status.stop();
	}

	@Override
	public void terminate() {
		status.terminate();
	}

	@Override
	public void anexarDisco(Storage disco) {
		status.anexarDisco(disco);
	}

	@Override
	public void suspend() {
		status.suspend();
	}
	double getCustoCpu(){
		return this.cpu.getClockSpeedGhz() * 0.15;
	}
	double getCustoMemoria(){
		return this.memoria.getRamGb() * 0.02;
	}
	double getCustoStorage(){
		double custoStorage = 0.0;
		for (Storage disco : this.discos) {
			custoStorage += disco.getCapacity() * 0.0005;
		}
		return custoStorage;
	}
	@Override
	public double calcularCustoHora() {
		return status.calcularCustoHora();
	}
	
	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public StatusVirtualMachine getStatus() {
		return this.status.getStatus();
	}
	void setStatus(StateVirtualMachine status){
		this.status = status;
	}
	
	public CPU getCpu() {
		return this.cpu;
	}

	public Memoria getMemoria() {
		return this.memoria;
	}

	public List<Storage> getDiscos() {
		return Collections.unmodifiableList(this.discos);
	}

}
