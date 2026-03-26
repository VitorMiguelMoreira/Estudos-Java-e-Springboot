package br.com.vitor.formasGeometricas.app;
import br.com.vitor.formasGeometricas.core.*;
import br.com.vitor.formasGeometricas.model.*;

public class MainApp {
	public static void main(String[] args) {
		FormaGeometrica formas[] = new FormaGeometrica[4];
		
		formas[0] = new Quadrado(4);
		formas[1] = new Cubo(6.1);
		formas[2] = new Circulo(4.23);
		formas[3] = new Paralelepipedo(3.2, 6.75, 8.29);
		
		for(FormaGeometrica f: formas) {
			System.out.println(f);
		}
	}
}	