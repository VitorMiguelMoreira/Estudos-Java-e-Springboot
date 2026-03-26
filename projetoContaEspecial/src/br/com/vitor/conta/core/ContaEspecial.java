package br.com.vitor.conta.core;

public class ContaEspecial extends Conta{
	private double limite;

	public ContaEspecial(String nomeTitular, String cpfTitular, int numeroConta, int digitoVerif, double saldo, double limite) {
		super(nomeTitular, cpfTitular, numeroConta, digitoVerif, saldo);
		this.limite = limite;
	}
	
	public String toString() {
		return this.nomeTitular + " - " + this.cpfTitular + " - " + this.numeroConta + "." + this.digitoVerif + " - R$" + this.saldo + " - Limite: R$ " + limite;
	}
	
	public double depositar(double valor) {
		super.saldo += valor;
		return this.saldo;
	}
	
	@Override
	public boolean sacar(double valor) {
		if(super.saldo + this.limite >= valor) {
			super.saldo -= valor;
			return true;
		}
		return false;
	}
}
