package pedidos;

public class PresupuestoPedido {
	// AÑADE calcularSubtotal(double precioUnitario, int unidades)
	// AÑADE calcularDescuento(double subtotal, double porcentaje)
	// AÑADE calcularTotal(double subtotal, double descuento)
	
	public double calcularSubtotal(double precioUnitario, int unidades) {
		return precioUnitario*unidades;
	}
	
	public double calcularDescuento(double subtotal, double porcentaje) {
		return subtotal * porcentaje / 100.00;
	}
	
	/*public double calcularTotal(double subtotal, double descuento) {
		return subtotal - descuento;
	}*/
	
}
