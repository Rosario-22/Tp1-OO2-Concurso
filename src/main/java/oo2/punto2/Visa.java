package oo2.punto2;
/*Los pagos con tarjeta de crédito Visa tienen un descuento del 3% sobre el costo
total de las bebidas. */

public class Visa extends TarjetaCredito {

    public static final double DESCUENTO = 0.03;
    public double calcularDescuento(double subtotalPlatos, double subtotalBebidas) {
        return subtotalBebidas * DESCUENTO; 
    }
}

