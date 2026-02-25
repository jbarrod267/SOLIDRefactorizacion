package ejercicio2;

public class MainPago {

	public static void main(String[] args) {

		IMetodoPago paypal = new PayPal();
		IMetodoPago tarjeta = new TarjetaCredito();

		PagoService servicio1 = new PagoService(paypal);
		PagoService servicio2 = new PagoService(tarjeta);

		servicio1.pagar(19.99);
		servicio2.pagar(49.90);
	}
}