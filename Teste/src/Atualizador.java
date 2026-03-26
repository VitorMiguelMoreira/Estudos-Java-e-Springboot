
public class Atualizador {
	public double indice;

	public Atualizador(double indice) {
		super();
		this.indice = indice;
	}

	public double getIndice() {
		return indice;
	}

	public void setIndice(double indice) {
		this.indice = indice;
	}
	
	public double atualizarPreco(Produto p) {
		double precoReajuste = p.getPreco() + (p.getPreco() * indice /100);
		return precoReajuste;
	}
}
