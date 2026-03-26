package br.com.vitor.fakeErp.core;

public class CalculadorDeImposto implements InterfaceOracleERP, MsInterface, SapInterface{
	
	public void calcularImposto(String documentoFiscal) {
		System.out.println("Calculando imposto do documento " + documentoFiscal);
	}

	@Override
	public void calculateTaxes(String doc) {
		// chamar o método de negócio
		this.calcularImposto(doc);
	}

	@Override
	public void calculateSapTaxes(String doc) {
		// chamar o método de negócio
		this.calcularImposto(doc);
	}

	@Override
	public void calculateMsTaxes(String doc) {
		// chamar o método de negócio
		this.calcularImposto(doc);
	}
}
