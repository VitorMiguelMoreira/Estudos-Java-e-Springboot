package projetoClasseAbstrata;

public class Carro extends Veiculo {
	
	private int km;

	public Carro(String marcaModelo, String ano, int km) {
		super(marcaModelo, ano);
		this.km = km;
	}

	@Override
	public void acelerar() {
		System.out.println("Carro " + super.marcaModelo + " acelera no acelerador");
	}

	@Override
	public void frear() {
		System.out.println("Carro " + super.marcaModelo + " freia no freio de mão");
	}

	public int getKm() {
		return km;
	}

	public void setKm(int km) {
		this.km = km;
	}
}
