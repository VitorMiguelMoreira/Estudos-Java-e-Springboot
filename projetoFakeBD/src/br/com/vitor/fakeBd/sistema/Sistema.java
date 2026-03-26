package br.com.vitor.fakeBd.sistema;
import br.com.vitor.fakeBd.fabricantes.*;
import br.com.vitor.fakeBd.interfacce.*;

public class Sistema {
	public static void main(String[] args) {
		InterfaceBD ibd;
		
		ibd = new MySQLBd();
		
		ibd.conectar("Admin", "1234");
		ibd.executar("SELECT * FROM tbl_func;");
		ibd.desconectar();
	}
}
