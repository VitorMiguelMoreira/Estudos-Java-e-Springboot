package br.com.vitor.formasGeometricas.core;
import br.com.vitor.formasGeometricas.model.*;

public class Paralelepipedo extends FormaGeometrica implements Forma3D{
	public double profundidade, altura, largura;

	public Paralelepipedo(double profundidade, double altura, double largura) {
		super();
		this.profundidade = profundidade;
		this.altura = altura;
		this.largura = largura;
	}

	@Override
	public double calcularVolume() {
		return profundidade*altura*largura;
	}

	@Override
	public String toString() {
		return "O paralelepipedo de altura" + this.altura + " profundidade " + this.profundidade + " largura "+ this.largura + " tem volume " + this.calcularVolume();
	}
	
	
}
