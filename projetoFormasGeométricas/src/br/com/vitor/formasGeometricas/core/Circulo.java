package br.com.vitor.formasGeometricas.core;
import br.com.vitor.formasGeometricas.model.*;

public class Circulo extends FormaGeometrica implements Forma2d{
	public double raio;

	public Circulo(double raio) {
		super();
		this.raio = raio;
	}

	@Override
	public double calcularArea() {
		return raio*raio*Math.PI;
	}

	@Override
	public double calcularPerimetro() {
		return raio*2*Math.PI;
	}

	@Override
	public String toString() {
		return "Circulo de raio: " + this.raio + " Area: " + this.calcularArea() + " Perimetro: " + this.calcularPerimetro();
	}
	
	
}
