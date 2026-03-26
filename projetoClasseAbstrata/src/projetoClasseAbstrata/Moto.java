package projetoClasseAbstrata;

public class Moto extends Veiculo{

	private int km;

	public Moto(String marcaModelo, String ano, int km) {
		super(marcaModelo, ano);
		this.km = km;
	}

	@Override
	public void acelerar() {
		System.out.println("Moto " + super.marcaModelo + " acelera na mão");
	}

	@Override
	public void frear() {
		System.out.println("Moto " + super.marcaModelo + " freia no pedal");
	}

	public int getKm() {
		return km;
	}

	public void setKm(int km) {
		this.km = km;
	}
}
