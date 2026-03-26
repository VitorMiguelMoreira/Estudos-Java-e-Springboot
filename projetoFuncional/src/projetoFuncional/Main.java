package projetoFuncional;

public class Main {
	public static void main(String[] args) {
		
		InterfaceX obj = new InterfaceX() {
			public int metodo(int valor) {
				return valor*2;
			}
		};
		
		InterfaceX obj2 = new InterfaceX() {
			public int metodo(int valor) {
				return valor*4;
			}
		};
		
		InterfaceX obj3 = (n) -> {return n * 5; };
		InterfaceX obj4 = (n) -> {return n * n * n;};
		
		System.out.println("Retorno da instância 1 = " + obj.metodo(5));
		System.out.println("Retorno da instância 2 = " + obj2.metodo(5));
		System.out.println("Retorno do lambda    3 = " + obj3.metodo(5));
		System.out.println("Retorno do lambda    4 = " + obj4.metodo(5));
		
		
		System.out.println("Soma das instâncias    = " + (obj.metodo(5) + obj2.metodo(5) + obj3.metodo(5) + obj4.metodo(5)));
	}
}
