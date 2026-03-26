package br.com.vitor.formasGeometricas.core;
import br.com.vitor.formasGeometricas.model.*;

public class Quadrado extends FormaGeometrica implements Forma2d{
	
	public double lado;
	
	
	public Quadrado(double lado) {
		super();
		this.lado = lado;
	}

	@Override
	public String toString() {
		return "O lado do quadrado é: " + this.lado + " Perimetro é: " + this.calcularPerimetro() + " A área é:" + this.calcularArea();
	}

	@Override
	public double calcularArea() {
		return this.lado * this.lado;
	}

	@Override
	public double calcularPerimetro() {
		// TODO Auto-generated method stub
		return this.lado * 4;
	}

}
