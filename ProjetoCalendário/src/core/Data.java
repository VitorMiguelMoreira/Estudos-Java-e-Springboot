package core;

public class Data {
	private int ano;
	private int dia;
	private DiaDaSemana diaDaSemana;
	private Mes mes;
	
	public String exibeData() {
		return dia + "/" + mes + "/" + ano + " (" + diaDaSemana + ")";
	}

	public Data(int ano, int dia, DiaDaSemana diaDaSemana, Mes mes) {
		super();
		this.ano = ano;
		this.dia = dia;
		this.diaDaSemana = diaDaSemana;
		this.mes = mes;
	}
	
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	public int getDia() {
		return dia;
	}
	public void setDia(int dia) {
		this.dia = dia;
	}
	public DiaDaSemana getDiaDaSemana() {
		return diaDaSemana;
	}
	public void setDiaDaSemana(DiaDaSemana diaDaSemana) {
		this.diaDaSemana = diaDaSemana;
	}
	public Mes getMes() {
		return mes;
	}
	public void setMes(Mes mes) {
		this.mes = mes;
	}
	
	
}
