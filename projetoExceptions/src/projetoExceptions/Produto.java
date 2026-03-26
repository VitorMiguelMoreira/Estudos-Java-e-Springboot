package projetoExceptions;

public class Produto {
	private int id;
	private String descricao;
	
	public int getId() {
		
		return id;
	}
	public void setId(int id) throws VitorException{
		if (id <= 0) {
			throw new VitorException("ID não pode ser negativo ou zero");
		}
		this.id = id;
	}
	public String getDescricao() {
		
		return descricao;
	}
	public void setDescricao(String descricao) throws VitorException{
		if (id <= 0) {
			throw new VitorException("Descricao obrigatória");
		}
		this.descricao = descricao;
	}
	
	@Override
	public String toString() {
		return "Produto id: " + id + ", descricao: " + descricao;
	}
	
}
