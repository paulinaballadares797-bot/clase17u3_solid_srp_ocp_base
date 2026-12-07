public class CalculadoraFactura {
    public double calcularSubtotalConDescuento(Factura factura, PoliticaDescuento politica) {
        // TODO 1 (SRP): Restar al montoBase de la factura el descuento calculado por politica.
        double descuento = politica.calcularDescuento(factura.getMontoBase());
        return factura.getMontoBase() - descuento;
    }

    public double calcularIva(double subtotal) {
        // TODO 1 (SRP): Calcular el 15% de IVA sobre el subtotal (subtotal * 0.15).
        return subtotal * 0.15;
    }

    public double calcularTotal(Factura factura, PoliticaDescuento politica) {
        // TODO 1 (SRP): Sumar subtotal con descuento + su IVA correspondiente.
        double subtotal = calcularSubtotalConDescuento(factura, politica);
        return subtotal + calcularIva(subtotal);
    }
}

