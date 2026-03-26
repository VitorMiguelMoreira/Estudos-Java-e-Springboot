package br.com.vitor.conta.ui;
import br.com.vitor.conta.core.*;
import java.util.Scanner;

public class Banco {
	public static void main(String[] args) {
		double valor = 0;
		int opcao = 4;
		int cont = 0;
		Scanner teclado = new Scanner(System.in);
		
		Conta c = new Conta("134514534", "Abubublé", 5234, 500, 0);
		ContaEspecial e = new ContaEspecial("134514534", "Abubublé", 5233, 500, 100, 1000);
		
		System.out.println("====================Vitor Bank====================");
		
		System.out.println("Insira a sua conta: ");
		cont = teclado.nextInt();
		
		System.out.println("Opções do banco: \n1- Exibir informações\n2- Depositar\n3- Sacar\n4- Sair");
		
		do {
			System.out.println("Opção escolhida:");
			
			if(cont == c.getNumeroConta()) {
				opcao = teclado.nextInt();
				if(opcao == 1) {
					System.out.println(c);
				}
				else if(opcao == 2) {
					System.out.println("Insira o valor a ser depositado:");
					valor = teclado.nextDouble();
					c.depositar(valor);
					System.out.println("Depósito realizado!");
				}
				else if(opcao == 3) {
					System.out.println("Insira o valor a ser sacado:");
					valor = teclado.nextDouble();
					if(c.sacar(valor)) {
						System.out.println("Saque realizado!");
					}
					else {
						System.out.println("Saldo ou limite insuficiente.");
					}
				}
				else if(opcao == 4) {
					System.out.println("Sistema encerrado!");
				}
				else {
					System.out.println("Opção inválida");
				}
				
			}
			
			else if (cont == e.getNumeroConta()) {
				opcao = teclado.nextInt();
				if(opcao == 1) {
					System.out.println(e);
				}
				else if(opcao == 2) {
					System.out.println("Insira o valor a ser depositado:");
					valor = teclado.nextDouble();
					e.depositar(valor);
					System.out.println("Depósito realizado!");
				}
				else if(opcao == 3) {
					System.out.println("Insira o valor a ser sacado:");
					valor = teclado.nextDouble();
					if(e.sacar(valor)) {
						System.out.println("Saque realizado!");
					}
					else {
						System.out.println("Saldo ou limite insuficiente.");
					}
				}
				else if(opcao == 4) {
					System.out.println("Sistema encerrado!");
				}
				else {
					System.out.println("Opção inválida");
				}
			}
			else {
				System.out.println("Opção Inválida!");
			}
			
		}while(opcao != 4);
		
		teclado.close();
	}
}
