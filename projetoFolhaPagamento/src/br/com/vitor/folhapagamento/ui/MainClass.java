package br.com.vitor.folhapagamento.ui;
import br.com.vitor.folhapagamento.core.*;

public class MainClass {
	public static void main(String[] args) {
		Funcionario funcionarios[] = new Funcionario[10];
		
		funcionarios[0] = new Chefe("Rodrigo", 1, 10000.00, 6000.00, 1500.00);
		funcionarios[1] = new Horista("Adilson", 2, 192, 50.00);
		funcionarios[2] = new Empreiteiro("Fábio", 3, 200.00);
		funcionarios[3] = new Empreiteiro("Tiago", 7, 250.00);
		funcionarios[4] = new Horista("Enzo", 8, 200, 45.00);
		funcionarios[5] = new Comissionista("Vinicius", 10, 6000.00, 3200.00);
		funcionarios[6] = new Comissionista("Marina", 11, 6000.00, 2600.00);
		funcionarios[7] = new Empreiteiro("Luiza", 12, 365.00);
		funcionarios[8] = new Horista("Antonio", 15, 170, 60.00);
		funcionarios[9] = new Chefe("Malenia da Silva", 16, 14000.00, 6500.00, 2300.00);
		
		for(Funcionario f: funcionarios) {
			System.out.println(String.format("| o | Registro func.: %2d | Nome: %30s | Salário: R$ %9.2f| o |", f.getNumeroRegistro(), f.getNome(), f.calcularSalario()));
			System.out.println("| o |----------------------------------------------------------------------------------| o |");
		}
	}
}
