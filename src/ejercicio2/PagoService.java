package ejercicio2;

public class PagoService {

	private IMetodoPago metodoPago;

	public PagoService(IMetodoPago metodoPago) {
		this.metodoPago = metodoPago;
	}

	public void pagar(double cantidad) {
		metodoPago.procesar(cantidad);
	}
}