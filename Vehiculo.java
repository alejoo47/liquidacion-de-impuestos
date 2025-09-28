public class Vehiculo {
    private String marca;
    private String linea;
    private int modelo;
    private double valorComercial;
    private boolean esServicioPublico;
    private double porcentajeProntoPago;
    private double porcentajeTrasladoCuenta;

    public Vehiculo(String marca, String linea, int modelo, boolean esServicioPublico, double porcentajeProntoPago, double porcentajeTrasladoCuenta) {
        this.marca = marca;
        this.linea = linea;
        this.modelo = modelo;
        this.esServicioPublico = esServicioPublico;
        this.porcentajeProntoPago = porcentajeProntoPago;
        this.porcentajeTrasladoCuenta = porcentajeTrasladoCuenta;
    }

    public String getMarca() {
        return marca;
    }

    public String getLinea() {
        return linea;
    }

    public int getModelo() {
        return modelo;
    }

    public double getValorComercial() {
        return valorComercial;
    }

    public void setValorComercial(double valorComercial) {
        this.valorComercial = valorComercial;
    }

    public boolean esServicioPublico() {
        return esServicioPublico;
    }

    public double getPorcentajeProntoPago() {
        return porcentajeProntoPago;
    }

    public double getPorcentajeTrasladoCuenta() {
        return porcentajeTrasladoCuenta;
    }
}