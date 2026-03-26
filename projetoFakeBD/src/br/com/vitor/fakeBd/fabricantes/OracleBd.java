package br.com.vitor.fakeBd.fabricantes;
import br.com.vitor.fakeBd.interfacce.*;

public class OracleBd implements InterfaceBD{

	@Override
	public void conectar(String usuario, String senha) {
		System.out.println("Conecting Oracle bank to the user: " + usuario + " with password " + senha);
	}

	@Override
	public void executar(String comando) {
		System.out.println("oracle> " + comando);
		
	}

	@Override
	public void desconectar() {
		System.out.println("Shutting down the Oracle operations");
	}

}
