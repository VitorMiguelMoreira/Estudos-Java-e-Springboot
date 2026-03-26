package br.com.vitor.fakeErp.ui;
import br.com.vitor.fakeErp.core.*;

public class UserInterface {
	public static void main(String[] args) {
		 
		InterfaceOracleERP ioerp = new CalculadorDeImposto();
		ioerp.calculateTaxes("nf.xml");
		
		MsInterface mserp = new CalculadorDeImposto();
		mserp.calculateMsTaxes("bill.xml");
		
		SapInterface saperp = new CalculadorDeImposto();
		saperp.calculateSapTaxes("nf0011921.xml");
	}
}
