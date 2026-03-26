package br.com.vitor.conta.core;

public class Conta {
	protected String nomeTitular;
	protected String cpfTitular;
	protected int numeroConta;
	protected int digitoVerif;
	protected double saldo;
	
	public Conta(String nomeTitular, String cpfTitular, int numeroConta, int digitoVerif, double saldo) {
		super();
		this.nomeTitular = nomeTitular;
		this.cpfTitular = cpfTitular;
		this.numeroConta = numeroConta;
		this.digitoVerif = digitoVerif;
		this.saldo = saldo;
	}
	
	public String toString() {
		return this.nomeTitular + " - " + this.cpfTitular + " - " + this.numeroConta + "." + this.digitoVerif + " - R$" + this.saldo;
	}

	public double depositar(double valor) {
		this.saldo += valor;
		return this.saldo;
	}
	
	public boolean sacar(double valor) {
		if(saldo >= valor) {
			this.saldo -= valor;
			return true;
		}
		return false;
	}
	
	public String getNomeTitular() {
		return nomeTitular;
	}

	public void setNomeTitular(String nomeTitular) {
		this.nomeTitular = nomeTitular;
	}

	public String getCpfTitular() {
		return cpfTitular;
	}

	public void setCpfTitular(String cpfTitular) {
		this.cpfTitular = cpfTitular;
	}

	public int getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(int numeroConta) {
		this.numeroConta = numeroConta;
	}

	public int getDigitoVerif() {
		return digitoVerif;
	}

	public void setDigitoVerif(int digitoVerif) {
		this.digitoVerif = digitoVerif;
	}

	public double getSaldo() {
		return saldo;
	}
	
	
}
