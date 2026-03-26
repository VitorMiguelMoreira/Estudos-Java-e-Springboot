import java.util.ArrayList;
import java.util.function.*;

public class MainClass {
	
	public static void exibePorCriterio(ArrayList<Cliente> lista, Predicate<Cliente> predicate) {
		 lista.forEach(c -> {
			 if(predicate.test(c)){
				 System.out.println(c);
			 }
		 	});
	}
	
	public static void main(String[] args) {
		
		ArrayList<Cliente> lista = new ArrayList<Cliente>();
		
		lista.add(new Cliente(1, "Verissimio", "76709360024", true));
		lista.add(new Cliente(2, "Questinaldo", "62188417070", false));
		lista.add(new Cliente(3, "Sarimina", "35849984097", true));
		lista.add(new Cliente(4, "Valtemario", "19631466035", true));
		lista.add(new Cliente(5, "Andrezi", "53401394096", false));
		lista.add(new Cliente(6, "Caranissio", "64612085000", true));
		lista.add(new Cliente(7, "Estronindo", "57540033070", true));
		lista.add(new Cliente(8, "Oscariolio", "76626655000", false));
		lista.add(new Cliente(9, "Falandriel", "94356326024", true));
		
		System.out.println("--------------------------------Todos-------------------------------");
		
		lista.forEach( c -> {
			System.out.println(c);
		});
		
		System.out.println("--------------------------------Ativos------------------------------");
		exibePorCriterio(lista, c -> c.isAtivo());
		
		System.out.println("------------------------------Nome Grande---------------------------");
		exibePorCriterio(lista, c -> c.getNome().length() > 9);
	}
}
