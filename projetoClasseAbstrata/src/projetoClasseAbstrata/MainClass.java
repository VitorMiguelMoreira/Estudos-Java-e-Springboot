package projetoClasseAbstrata;

public class MainClass {
	public static void main(String args[]) {

		Veiculo v = new Carro("Bmw", "2045", 0);
		Veiculo m = new Moto("Ninja", "2010", 0);
		
		v.acelerar();
		v.frear();
		m.acelerar();
		m.frear();
	}
}
