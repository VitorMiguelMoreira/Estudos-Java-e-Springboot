import java.util.*;
import java.io.*;

public class MainClass {
	public static void main(String[] args) {
		String nomeArquivo = "dados.bin";
		
//		try {
//			File f = new File(nomeArquivo);
//			FileOutputStream fo = new FileOutputStream(f);
//			ObjectOutputStream out = new ObjectOutputStream(fo);
//			
//			for(int i = 10; i< 30; i++) {
//				Produto p = new Produto(i, "Produto - "+i, i*10);
//				out.writeObject(p);
//			}
//			out.close();
//			fo.close();
//		}
//		catch(IOException ex) {
//			System.out.println("Erro ao gravar registros" + ex.getMessage());
//		}
		
		try {
			
			File f = new File(nomeArquivo);
			FileInputStream fi = new FileInputStream(f);
			ObjectInputStream ino = new ObjectInputStream(fi);
			
			Produto p;
			while((p = (Produto)ino.readObject()) != null) {
				System.out.println(p);
			}
			
			ino.close();
			fi.close();
		} 
		catch(EOFException ex){
			System.out.println("Você chegou ao fim da leitura.");
		}
		catch (IOException ex) {
			System.out.println("Erro ao ler registros " + ex.getMessage());
		}
		catch(Exception ex) {
			System.out.println("Erro ao ler registros" + ex.getMessage());
		}
		
	}
}
