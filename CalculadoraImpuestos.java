public class CalculadoraImpuestos {
    private static final double DESCUENTO_SERVICIO_PUBLICO_FIJO = 100000.0;

    public double calcularValorFinal(Vehiculo vehiculo) {
        double valorActual = vehiculo.getValorComercial();

        if (vehiculo.getPorcentajeProntoPago() > 0) {
            double descuento = valorActual * (vehiculo.getPorcentajeProntoPago() / 100.0);
            valorActual -= descuento;
        }

        if (vehiculo.esServicioPublico()) {
            valorActual -= DESCUENTO_SERVICIO_PUBLICO_FIJO;
        }

        if (vehiculo.getPorcentajeTrasladoCuenta() > 0) {
            double descuento = valorActual * (vehiculo.getPorcentajeTrasladoCuenta() / 100.0);
            valorActual -= descuento;
        }

        return Math.max(0, valorActual); 
    }
}