
public class Produto {
	private int ID;
	private String descricao;
	private double preco;
	
	public Produto(int iD, String descricao, double preco) {
		super();
		ID = iD;
		this.descricao = descricao;
		this.preco = preco;
	}
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	@Override
	public String toString() {
		return "Produto:  Id: " + ID + " - Descrição: " + descricao + " - Preço: " + preco;
	}
	
}
