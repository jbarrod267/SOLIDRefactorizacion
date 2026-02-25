package ejercicio4;

public class PrestamoService {

	private InventarioService inventario;

	public PrestamoService(InventarioService inventario) {
		this.inventario = inventario;
	}

	public boolean prestar(String isbn) {

		Libro libro = inventario.buscarPorIsbn(isbn);

		if (libro == null) {
			return false;
		}

		if (libro.getEstado() == EstadoLibro.PRESTADO) {
			return false;
		}

		libro.setEstado(EstadoLibro.PRESTADO);
		return true;
	}

	public boolean devolver(String isbn) {

		Libro libro = inventario.buscarPorIsbn(isbn);

		if (libro == null) {
			return false;
		}

		if (libro.getEstado() == EstadoLibro.DISPONIBLE) {
			return false;
		}

		libro.setEstado(EstadoLibro.DISPONIBLE);
		return true;
	}
}