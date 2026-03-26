import java.util.Scanner;


public class VitorBank {
	public static void main(String args[]) {
		int opcao, inv;
		Scanner teclado = new Scanner(System.in);
		Conta c1 = new Conta(1234, 32, "Adamastor", "324.214.321-99", 0);
		
		opcao = 0;
		inv = 0;
		System.out.println("---Vitor Bank---");
		System.out.println("Você tem as opções:\n1 - Exibir informações\n2 - Depositar\n3 - Transferir\n4 - Sair");
		
		
		do {
			System.out.println("Insira a opção:");
			opcao = teclado.nextInt();
			if(opcao == 1) {
				System.out.println(c1.exibirInfo());
			}
			else if(opcao == 2) {
				System.out.println("Insira o valor a ser depositado:");
				c1.valor = teclado.nextDouble();
				c1.depositar(c1.valor);
				System.out.println("Novo saldo: R$ "+ c1.exibirSaldo());
			}
			else if(opcao == 3) {
				System.out.println("Insira o valor a ser retirado:");
				c1.valor = teclado.nextDouble();
				if(c1.sacar(c1.valor)) {
					System.out.println("Novo saldo: R$ "+ c1.exibirSaldo());
				}
				else{
					System.out.println("Operação inválida");
				}
			}
			else if(opcao == 4) {
				System.out.println("Você escolheu sair");
			}
			else {
				inv += 1;
				if (inv == 4) {
					System.out.println("Opção inválida. Bloqueando operações");
				}
				else if (inv < 4) {
					System.out.println("Opção inválida, tente novamente");
					
				}
			}
			
			
		} while (opcao != 4 && inv < 4);
		
		
		teclado.close();
	}
}
