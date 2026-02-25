package ejercicio3;

public class Main {

	public static void main(String[] args) {

		Impresora basica = new ImpresoraBasica();
		Impresora multi = new Multifuncion();

		basica.imprimir("Hola");

		multi.imprimir("Contrato");

		Escaner escaner = new Multifuncion();
		escaner.escanear();

		Fax fax = new Multifuncion();
		fax.enviarFax("123456789");
	}
}