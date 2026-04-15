package oo2.punto2;
/*Los pagos con tarjeta de crédito Mastercard tienen un 2% de descuento sobre
el costo total de los platos principales */
public class MasterCard extends TarjetaCredito {
   
    public static final double DESCUENTO = 0.02;
    public double calcularDescuento(double subtotalPlatos, double subtotalBebidas) {
        return subtotalPlatos * DESCUENTO; 
    }
}
