package ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class InventarioService {

	private List<Libro> libros;

	public InventarioService() {
		this.libros = new ArrayList<>();
	}

	public void agregar(Libro libro) {
		libros.add(libro);
	}

	public boolean eliminarPorIsbn(String isbn) {
		Libro libro = buscarPorIsbn(isbn);

		if (libro == null) {
			return false;
		}

		libros.remove(libro);
		return true;
	}

	public Libro buscarPorIsbn(String isbn) {
		for (Libro libro : libros) {
			if (libro.getIsbn().equals(isbn)) {
				return libro;
			}
		}
		return null;
	}

	public List<Libro> getLibros() {
		return libros;
	}
}