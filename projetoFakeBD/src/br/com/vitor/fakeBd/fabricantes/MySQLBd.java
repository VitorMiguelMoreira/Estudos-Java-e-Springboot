package br.com.vitor.fakeBd.fabricantes;
import br.com.vitor.fakeBd.interfacce.*;

public class MySQLBd implements InterfaceBD{

	@Override
	public void conectar(String usuario, String senha) {
		System.out.println("Conectando banco MySQL com usuário: " + usuario + " de senha " + senha);
	}

	@Override
	public void executar(String comando) {
		System.out.println("mysql> " + comando);
		
	}

	@Override
	public void desconectar() {
		System.out.println("Desconectando do banco MySQL");
	}

}
