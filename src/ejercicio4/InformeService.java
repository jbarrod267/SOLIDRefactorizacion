package ejercicio4;

import java.util.List;

public class InformeService {

	public String informeDetallado(List<Libro> libros) {

		StringBuilder sb = new StringBuilder();
		sb.append("=== INFORME DETALLADO ===\n");

		for (Libro libro : libros) {
			sb.append("- ").append(libro.getIsbn()).append(" | ").append(libro.getTitulo()).append(" | ")
					.append(libro.getAutor()).append(" | ").append(libro.getEstado()).append("\n");
		}

		return sb.toString();
	}

	public String informeDisponibles(List<Libro> libros) {

		StringBuilder sb = new StringBuilder();
		sb.append("=== INFORME DISPONIBLES ===\n");

		for (Libro libro : libros) {
			if (libro.getEstado() == EstadoLibro.DISPONIBLE) {
				sb.append("- ").append(libro.getTitulo()).append("\n");
			}
		}

		return sb.toString();
	}

	public String informePrestados(List<Libro> libros) {

		StringBuilder sb = new StringBuilder();
		sb.append("=== INFORME PRESTADOS ===\n");

		for (Libro libro : libros) {
			if (libro.getEstado() == EstadoLibro.PRESTADO) {
				sb.append("- ").append(libro.getTitulo()).append("\n");
			}
		}

		return sb.toString();
	}
}