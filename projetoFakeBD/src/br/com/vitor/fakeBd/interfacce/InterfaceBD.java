package br.com.vitor.fakeBd.interfacce;

public interface InterfaceBD {

	public void conectar(String usuario, String senha);
	public void executar(String comando);
	public void desconectar();
}
