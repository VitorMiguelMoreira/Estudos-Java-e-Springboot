package projetoHeranca;

public class Sistema {
	public static void main(String[] args) {
		Estudante p = new Estudante();
		
		p.setNome("Adamastor");
		p.setEmail("adma00@gmail.com");
		p.setTelefone("(19) 99342-5482");
		p.setCurso("Desenv. Sistemas");
		p.setRa(32402);
		
		System.out.println(p.exibir());
	}
}
