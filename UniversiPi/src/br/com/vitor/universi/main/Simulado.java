package br.com.vitor.universi.main;
import br.com.vitor.universi.core.*;
import java.util.Scanner;

public class Simulado {
	public static void main(String[] args) {
		int pontos = 0;
		Scanner teclado = new Scanner(System.in);
		String minhaResposta;
		
		Questao questoes[] = new Questao[5];
		questoes[0] = new QuestaoComDica("Quanto vale 1+1?", "2","Insira o número resultante da conta");
		questoes[1] = new Questao("Quem descobriu o Brasil?", "Pedro Alvares Cabral");
		questoes[2] = new QuestaoMultiplaEscolha("Quantos dias tem um ano não bissexto?", "d", "200", "366", "400", "365");
		questoes[3] = new QuestaoComDica("Qual a fórmula da água?", "H2O", "A fórmula química da Água");
		questoes[4] = new Questao("Qual o nome do criador desse questionário?", "Vitor");
		
		for(Questao q: questoes) {
			System.out.println(q.aplicarQuestao());
			System.out.print("Resposta: ");
			minhaResposta = teclado.nextLine();
			if(q.corrigir(minhaResposta)) {
				pontos += 1;
				System.out.println("Resposta correta!");
			}
			else {
				System.out.println("Resposta errada!");
			}
		}
		
		System.out.printf("Você acertou %d questões de %d", pontos, questoes.length);
		
		teclado.close();
	}
}
