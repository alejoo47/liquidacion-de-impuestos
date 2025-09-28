import java.util.HashMap;

public class BaseDeDatosVehiculos {
    private static final HashMap<String, Double> valoresComerciales = new HashMap<>();

    static {
        valoresComerciales.put("FordTaurus2018", 55000000.0);
        valoresComerciales.put("ChevroletSpark2020", 38000000.0);
        valoresComerciales.put("ToyotaCorolla2022", 80000000.0);
        valoresComerciales.put("NissanVersa2019", 45000000.0);
    }

    public static double getValorComercial(String marca, String linea, int modelo) {
        String clave = marca + linea + modelo;
        return valoresComerciales.getOrDefault(clave, 0.0);
    }
}