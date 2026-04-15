package oo2.punto2;
//Correcciones :
//Revisa la responsabilidad de la tarjeta para el cálculo del costo 
// ¿Es responsabilidad de la Tarjeta calcular el total del pedido?  
// Generalmente, la tarjeta debería proveer el factor de descuento o aplicar el cargo, 
// pero el Pedido debería ser el dueño del cálculo final.
public abstract class TarjetaCredito {
    public double calcularDescuento(double subtotalPlatos, double subtotalBebidas) {
        return 0; 
    }
}

