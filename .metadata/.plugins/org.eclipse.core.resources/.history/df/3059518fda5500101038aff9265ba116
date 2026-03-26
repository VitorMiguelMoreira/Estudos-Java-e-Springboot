import java.util.ArrayList;
import java.util.List;

public class Loja {
	public static void main(String[] args) {
		List<Produto> lista;
		
		lista = new ArrayList<Produto>();
		
		lista.add(new Produto(1, "Computador", 2000));
		lista.add(new Produto(2, "Televisão", 7000));
		lista.add(new Produto(3, "Teclado", 350));
		
		for(Produto p: lista) {
			System.out.println(p);
		}
		
		System.out.println("------------------------------------------------------------------");
		lista.remove(1);
		
		lista.forEach((p) -> {
			p.setPreco(p.getPreco() * 1.10);
			System.out.println(p);
		});
	}
}
