package br.com.vitor.ecommerce.ui;
import br.com.vitor.ecommerce.core.*;

public class Loja {
	public static void main(String[] args) {
		Pedido p = new Pedido(1, "12/05/2025", 300.43, "Vitor", Status.Novo);
		
		System.out.println(p.exibir());
		
		p.setTotal(310.59);
		
		System.out.println("Valor com frete: \n" + p.exibir());
	}
}
