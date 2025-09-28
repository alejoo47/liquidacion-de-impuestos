import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.NumberFormat;

public class AplicacionImpuestos extends JFrame {

    private JTextField txtMarca, txtLinea, txtModelo, txtProntoPago, txtTrasladoCuenta;
    private JCheckBox chkServicioPublico;
    private JButton btnCalcular;
    private JTextArea areaResultados;
    private final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance();

    public AplicacionImpuestos() {
        super("Calculadora de Impuestos Vehiculares");
        configurarVentana();
        crearComponentes();
        agregarComponentes();
        agregarListeners();
    }

    private void configurarVentana() {
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void crearComponentes() {
        txtMarca = new JTextField(15);
        txtLinea = new JTextField(15);
        txtModelo = new JTextField(4);
        txtProntoPago = new JTextField("0.0", 4);
        txtTrasladoCuenta = new JTextField("0.0", 4);
        chkServicioPublico = new JCheckBox("Servicio Público");
        btnCalcular = new JButton("Calcular Impuesto");
        areaResultados = new JTextArea(10, 30);
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));
    }

    private void agregarComponentes() {
        JPanel panelEntrada = new JPanel(new GridLayout(6, 2, 10, 10));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Datos del Vehículo y Descuentos"));
        panelEntrada.add(new JLabel("Marca:"));
        panelEntrada.add(txtMarca);
        panelEntrada.add(new JLabel("Línea:"));
        panelEntrada.add(txtLinea);
        panelEntrada.add(new JLabel("Modelo (Año):"));
        panelEntrada.add(txtModelo);
        panelEntrada.add(new JLabel("Desc. Pronto Pago (%):"));
        panelEntrada.add(txtProntoPago);
        panelEntrada.add(new JLabel("Desc. Traslado Cuenta (%):"));
        panelEntrada.add(txtTrasladoCuenta);
        panelEntrada.add(new JLabel(""));
        panelEntrada.add(chkServicioPublico);

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnCalcular);

        JPanel panelResultados = new JPanel();
        panelResultados.setBorder(BorderFactory.createTitledBorder("Resultados de la Liquidación"));
        panelResultados.add(new JScrollPane(areaResultados));

        add(panelEntrada, BorderLayout.NORTH);
        add(panelBoton, BorderLayout.CENTER);
        add(panelResultados, BorderLayout.SOUTH);
    }

    private void agregarListeners() {
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarCalculo();
            }
        });
    }

    private void realizarCalculo() {
        try {
            String marca = txtMarca.getText().trim();
            String linea = txtLinea.getText().trim();
            int modelo = Integer.parseInt(txtModelo.getText().trim());
            double prontoPago = Double.parseDouble(txtProntoPago.getText().trim());
            double trasladoCuenta = Double.parseDouble(txtTrasladoCuenta.getText().trim());
            boolean esServicioPublico = chkServicioPublico.isSelected();

            if (trasladoCuenta <= prontoPago && trasladoCuenta > 0) {
                JOptionPane.showMessageDialog(this,
                    "El porcentaje de descuento por traslado de cuenta debe ser mayor que el de pronto pago.",
                    "Error de Validación",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            double valorComercial = BaseDeDatosVehiculos.getValorComercial(marca, linea, modelo);
            if (valorComercial == 0.0) {
                JOptionPane.showMessageDialog(this,
                    "No se encontró el valor comercial para el vehículo. Verifique los datos.",
                    "Vehículo no encontrado",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            Vehiculo vehiculo = new Vehiculo(marca, linea, modelo, esServicioPublico, prontoPago, trasladoCuenta);
            vehiculo.setValorComercial(valorComercial);

            CalculadoraImpuestos calculadora = new CalculadoraImpuestos();
            double valorFinal = calculadora.calcularValorFinal(vehiculo);

            StringBuilder sb = new StringBuilder();
            sb.append("--------------------------------------------------\n");
            sb.append(String.format("Valor Comercial: %s\n", formatoMoneda.format(valorComercial)));
            sb.append(String.format("Descuento Pronto Pago (%.2f%%): %s\n", prontoPago, formatoMoneda.format(valorComercial * (prontoPago / 100))));
            sb.append(String.format("Descuento Servicio Público: %s\n", vehiculo.esServicioPublico() ? formatoMoneda.format(100000) : "No aplica"));
            sb.append(String.format("Descuento Traslado Cuenta (%.2f%%): %s\n", trasladoCuenta, formatoMoneda.format((vehiculo.getValorComercial() - (vehiculo.getValorComercial() * (prontoPago / 100))) * (trasladoCuenta / 100))));
            sb.append("--------------------------------------------------\n");
            sb.append(String.format("Valor Total a Pagar: %s\n", formatoMoneda.format(valorFinal)));
            sb.append("--------------------------------------------------\n");
            areaResultados.setText(sb.toString());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Por favor, ingrese valores numéricos válidos en los campos correspondientes.",
                "Error de Formato",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AplicacionImpuestos().setVisible(true);
        });
    }
}