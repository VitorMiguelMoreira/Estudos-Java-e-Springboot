package ui;
import core.*;

public class Sla {
	public static void main(String args[]) {
		Data d = new Data(3851, 13, DiaDaSemana.Domingo, Mes.Abril);
		
		System.out.println(d.exibeData());
	}
}
