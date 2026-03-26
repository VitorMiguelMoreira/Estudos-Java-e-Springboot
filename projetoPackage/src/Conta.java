public class Conta {
	private int numeroConta;
	private int digitoVerif;
	private String nomeTitular;
	private String cpfTitular;
	private double saldo;
	public double valor;
	public Conta(int numeroConta, int digitoVerif, String nomeTitular, String cpfTitular, double saldoTitular) {
		super();
		this.numeroConta = numeroConta;
		this.digitoVerif = digitoVerif;
		this.nomeTitular = nomeTitular;
		this.cpfTitular = cpfTitular;
		this.saldo = saldoTitular;
		this.saldo = 0;
		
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
	public double getSaldo() {
		return saldo;
	}
	
	public String exibirInfo() {
		return "Conta: " + numeroConta + "/" + digitoVerif + " "+ nomeTitular + " ("+ cpfTitular + ")" + " - Saldo: R$ " + String.format("%.2f",saldo);
	}
	
	public void depositar(double valor) {
		this.saldo += this.valor;
	}
	
	public boolean sacar(double valor) {
		if(this.saldo >= this.valor) {
			this.saldo -= this.valor;
			return true;
		}
		else {
			return false;
		}
	}
	
	public String exibirSaldo() {
		return String.format("%.2f", this.saldo);
	}
}
