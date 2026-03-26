package projetoHeranca;

public class Estudante extends Pessoa {
	private int ra;
	private String curso;
	
	public String exibir() {
		return "Info pessoa: " + super.nome + ", " + super.email + ", " + super.telefone + "\nInfo estudante: " + this.ra + " " + this.curso;
	}

	public int getRa() {
		return ra;
	}
	public void setRa(int ra) {
		this.ra = ra;
	}
	public String getCurso() {
		return curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}
	
	
}
