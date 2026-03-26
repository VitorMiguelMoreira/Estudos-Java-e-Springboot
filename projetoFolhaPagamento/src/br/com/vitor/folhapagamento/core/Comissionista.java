package br.com.vitor.folhapagamento.core;

public class Comissionista extends Funcionario{
	private double salarioBase;
	private double comissao;
	
	public Comissionista(String nome, int numeroRegistro, double salarioBase, double comissao) {
		super(nome, numeroRegistro);
		this.salarioBase = salarioBase;
		this.comissao = comissao;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public void setSalarioBase(double salarioBase) {
		this.salarioBase = salarioBase;
	}

	public double getComissao() {
		return comissao;
	}

	public void setComissao(double comissao) {
		this.comissao = comissao;
	}
	
	@Override
	public double calcularSalario() {
		return this.salarioBase + (this.salarioBase*this.comissao/100);
	}
}
