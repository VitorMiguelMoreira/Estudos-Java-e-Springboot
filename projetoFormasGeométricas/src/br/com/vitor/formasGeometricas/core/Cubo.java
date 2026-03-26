package br.com.vitor.formasGeometricas.core;
import br.com.vitor.formasGeometricas.model.*;

public class Cubo extends FormaGeometrica implements Forma2d, Forma3D{
	protected double lado;

	public Cubo(double lado) {
		super();
		this.lado = lado;
	}

	@Override
	public double calcularArea() {
		return Math.pow(lado, 2);
	}

	@Override
	public double calcularPerimetro() {
		return this.lado*4;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Cubo de lado" + this.lado + " tem area " + this.calcularArea() + ", perimetro "  + this.calcularPerimetro() + " e volume " + this.calcularVolume();
	}

	@Override
	public double calcularVolume() {
		return Math.pow(lado, 3);
	}
	
	
	
}
