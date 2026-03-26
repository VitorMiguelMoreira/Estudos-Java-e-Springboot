package br.com.vitor.folhapagamento.core;

public class Horista extends Funcionario{
	private int horas;
	private double valorHora;
	
	public Horista(String nome, int numeroRegistro, int horas, double valorHora) {
		super(nome, numeroRegistro);
		this.horas = horas;
		this.valorHora = valorHora;
	}

	public int getHoras() {
		return horas;
	}

	public void setHoras(int horas) {
		this.horas = horas;
	}

	public double getValorHora() {
		return valorHora;
	}

	public void setValorHora(double valorHora) {
		this.valorHora = valorHora;
	}
	
	@Override
	public double calcularSalario() {
		return this.horas * this.valorHora;
	}
}
