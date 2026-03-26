import java.util.*;
import java.util.function.*;

public class MainClass {
	public static void main(String[] args) {
		ArrayList<Produto> lista = new ArrayList<Produto>();
		
		lista.add(new Produto(1, "Computador", 2000, 5));
		lista.add(new Produto(2, "Celular", 6000, 20));
		lista.add(new Produto(3, "Televisão", 10000, 10));
		lista.add(new Produto(4, "Notebook", 3500, 12));
		lista.add(new Produto(5, "Fone", 90, 50));
		
		lista.stream().filter(p -> p.getPreco() <= 100).forEach(p -> {
			System.out.println(p);
		});
		
		int estoque;
		
		estoque =  lista.stream().map(p -> p.getQuantidade()).reduce(0, (q1, q2) -> q1 + q2);
		System.out.println("Estoque: " + estoque);
		
		double patrimonio;
		patrimonio = lista.stream().map(p -> p.getPreco()*p.getQuantidade()).reduce(0.0, (q1, q2) -> q1 + q2);
		System.out.println("Partimônio: " + patrimonio);
	}
}
