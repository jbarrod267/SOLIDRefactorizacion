package ejercicio4;

public class EscritorConsola implements Escritor {

	@Override
	public void escribir(String texto) {
		System.out.println(texto);
	}
}