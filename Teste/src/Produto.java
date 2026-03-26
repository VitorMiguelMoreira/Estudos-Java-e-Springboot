
public class Produto {
	private int quantidade;
	private int preco;
	private String nome;
	
	
	
	public Produto(int quantidade, int preco, String nome) {
		super();
		this.quantidade = quantidade;
		this.preco = preco;
		this.nome = nome;
	}
	
	public String exibirInfo(){
		return quantidade + " " + nome + " " + preco;
	}

	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	public int getPreco() {
		return preco;
	}
	public void setPreco(int preco) {
		this.preco = preco;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	
}
