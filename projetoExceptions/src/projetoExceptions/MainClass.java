package projetoExceptions;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {
		
		try {
			Produto p = new Produto();
			p.setId(1);
			
			p.setDescricao("Yahuuuuuu");
			
			System.out.println(p);
		} catch(VitorException | InputMismatchException | ArithmeticException e) {
			System.out.println("Erro - " +e.getMessage());
		}
		
		try {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Digite o valor:");
		int n1 = teclado.nextInt();
		n1 -= 1;
		System.out.println(n1);
		}
		catch(Exception ex) {
			System.out.println("Epa!" + ex.getMessage());
		}
	}
}
