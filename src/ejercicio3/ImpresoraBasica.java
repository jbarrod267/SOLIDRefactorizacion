package ejercicio3;

public class ImpresoraBasica implements Impresora {

	@Override
	public void imprimir(String texto) {
		System.out.println("Imprimiendo: " + texto);
	}
}