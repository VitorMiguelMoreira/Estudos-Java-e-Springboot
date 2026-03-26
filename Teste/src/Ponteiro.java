
public class Ponteiro {
	public static void main(String args[]) {
//		Produto p1, p2, p3;

//		p1 = new Produto(1, 2000, "Computador");
		
//		System.out.println("P1 = " + p1.exibirInfo());
		
//		p2 = new Produto(p1.getQuantidade(), p1.getPreco(), p1.getNome());
//		p2.setPreco(1500);
//		p2.setQuantidade(2);
//		p3 = new Produto(p1.getQuantidade(), p1.getPreco(), p1.getNome());
//		p3.setPreco(872);
//		p3.setQuantidade(3);
//		Atualizador a = new Atualizador(5);
		
//		System.out.println("P3 = " + p3.exibirInfo());
//		System.out.println("P2 = " + p2.exibirInfo());
//		System.out.println("P1 = " + p1.exibirInfo());
		
//		System.out.println("Preço reajustado: ");
//		System.out.println("P2 = " + a.atualizarPreco(p2));
//		System.out.println("P3 = " + a.atualizarPreco(p3));
		
//		for(int i = 0; i < 100; i++) {
//			p1 = new Produto(i, 200, "Produto");
//		}
//		System.gc();
		
		String s1, s2;
		
		s1 = "Olá";
		//s2 = "Olá";
		s2 = s1;
		
		s2 = "Testando";
		
		System.out.println(s1);
		System.out.println(s2);
		//s1 = new String("Olá");
		//s2 = new String("Olá");
		
		if(s1 == s2) {
			System.out.println("Mesmo espaço de memória");
		}
		else {
			System.out.println("Diferentes espaços de memória");
		}
		
		if(s1.equals(s2)) {
			System.out.println("Mesmo conteúdo");
		}
		else {
			System.out.println("Diferente conteúdo");
		}
	}
}
