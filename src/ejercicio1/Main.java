package ejercicio1;

public class Main {
	public static void main(String[] args) {

		Empleado empleado = new Empleado(1, "Juan Pérez", "Desarrollador");
		EmpleadoRepository empRepo = new EmpleadoRepository();
		EmpleadoInforme empInf = new EmpleadoInforme();
		empRepo.guardarEmpleado(empleado);
		empInf.generarInforme(empleado);
		empRepo.eliminarEmpleado(empleado);
	}
}