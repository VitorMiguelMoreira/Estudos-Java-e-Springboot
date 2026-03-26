package br.com.vitor.userinterface;
import br.com.vitor.core.produto;

public class MainClass {
	public static void main (String args[]) {
		
		System.out.println("Teste de pacotes");
		produto p = new produto(12, "abofsildj", 50.0);
		System.out.println("Informações: " + p.exibirInfo());
	}
}
