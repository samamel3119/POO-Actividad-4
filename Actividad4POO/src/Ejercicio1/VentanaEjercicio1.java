package Ejercicio1;
import javax.swing.*;
import java.awt.*;
class ConstructorExcepcion extends Exception {
    public ConstructorExcepcion(String mensaje) {
        super(mensaje);
    }
}
class Cuenta {
    private final String titular;
    private final double saldoInicial;
    public Cuenta(String titular, double saldoInicial) throws ConstructorExcepcion {
        if (titular == null || titular.trim().isEmpty()) {
            throw new ConstructorExcepcion("Error en constructor: el titular no puede estar vacío.");
        }
        if (saldoInicial < 0) {
            throw new ConstructorExcepcion("Error en constructor: el saldo inicial no puede ser negativo (" + saldoInicial + ").");
        }
        this.titular = titular.trim();
        this.saldoInicial = saldoInicial;
    }
    public String toString() {
        return "Cuenta creada -> Titular: " + titular + " | Saldo: $" + saldoInicial;
    }
}
public class VentanaEjercicio1 extends JFrame {
    private final JTextField txtTitular;
    private final JTextField txtSaldo;
    private final JTextArea txtSalida;
    public VentanaEjercicio1() {
        setTitle("Ejercicio 1 - Excepciones");
        setSize(580, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        JPanel panelConstructor = new JPanel(new GridLayout(3, 2, 8, 8));
        panelConstructor.setBorder(BorderFactory.createTitledBorder("Ejercicio propuesto: Constructor que lanza excepción"));
        panelConstructor.add(new JLabel("Titular:"));
        txtTitular = new JTextField();
        panelConstructor.add(txtTitular);
        panelConstructor.add(new JLabel("Saldo inicial:"));
        txtSaldo = new JTextField();
        panelConstructor.add(txtSaldo);
        JButton btnCrearObjeto = new JButton("Intentar crear objeto");
        JButton btnLimpiar = new JButton("Limpiar consola");
        panelConstructor.add(btnCrearObjeto);
        panelConstructor.add(btnLimpiar);
        add(panelConstructor, BorderLayout.NORTH);
        txtSalida = new JTextArea();
        txtSalida.setEditable(false);
        add(new JScrollPane(txtSalida), BorderLayout.CENTER);
        JPanel panelCasos = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 6));
        panelCasos.setBorder(BorderFactory.createTitledBorder("Casos de prueba de excepciones"));
        JButton btnAritmetica = new JButton("División / 0");
        JButton btnNulo = new JButton("Objeto null");
        JButton btnIndice = new JButton("charAt(14)");
        JButton btnFormato = new JButton("parseInt(\"Número\")");
        panelCasos.add(btnAritmetica);
        panelCasos.add(btnNulo);
        panelCasos.add(btnIndice);
        panelCasos.add(btnFormato);
        add(panelCasos, BorderLayout.SOUTH);
        btnCrearObjeto.addActionListener(e -> probarConstructor());
        btnLimpiar.addActionListener(e -> txtSalida.setText(""));
        btnAritmetica.addActionListener(e -> {
            try {
                txtSalida.append("Ingresando al primer try...\n");
                double cociente = 10000 / 0;
                txtSalida.append("Cociente: " + cociente + "\n");
            } catch (ArithmeticException ex) {
                txtSalida.append("Capturada ArithmeticException: División por cero\n");
            } finally {
                txtSalida.append("Ejecutando bloque finally\n\n");
            }
        });
        btnNulo.addActionListener(e -> {
            try {
                Object objeto = null;
                objeto.toString();
            } catch (Exception ex) {
                txtSalida.append("Capturada Exception (" + ex.getClass().getSimpleName() + "): Ocurrió una excepción\n\n");
            } finally {
                txtSalida.append("Ejecutando segundo finally\n\n");
            }
        });
        btnIndice.addActionListener(e -> {
            try {
                String texto = "Programación";
                char c = texto.charAt(14);
                txtSalida.append("Carácter: " + c + "\n");
            } catch (StringIndexOutOfBoundsException ex) {
                txtSalida.append("Capturada StringIndexOutOfBoundsException: Índice fuera del límite\n\n");
            }
        });
        btnFormato.addActionListener(e -> {
            try {
                int numero = Integer.parseInt("Número");
                txtSalida.append("Número: " + numero + "\n");
            } catch (NumberFormatException ex) {
                txtSalida.append("Capturada NumberFormatException: Excepción de formato de número\n\n");
            } finally {
                txtSalida.append("Ejecutando finally de formato\n\n");
            }
        });
    }

    private void probarConstructor() {
        String titular = txtTitular.getText();
        String textoSaldo = txtSaldo.getText().trim();

        try {
            if (textoSaldo.isEmpty()) {
                throw new ConstructorExcepcion("Error en constructor: el campo saldo está vacío.");
            }
            double saldo = Double.parseDouble(textoSaldo);
            Cuenta cuenta = new Cuenta(titular, saldo);
            txtSalida.append("[ÉXITO] " + cuenta + "\n\n");
            JOptionPane.showMessageDialog(this, cuenta.toString(), "Objeto creado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            txtSalida.append("[NumberFormatException] El saldo debe ser numérico.\n\n");
            JOptionPane.showMessageDialog(this, "El saldo debe ser un número válido.", "Error de formato", JOptionPane.WARNING_MESSAGE);

        } catch (ConstructorExcepcion ex) {
            txtSalida.append("[EXCEPCIÓN DESDE CONSTRUCTOR] " + ex.getMessage() + "\n\n");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Excepción capturada", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEjercicio1().setVisible(true));
    }
}