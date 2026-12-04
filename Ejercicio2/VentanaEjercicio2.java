package Ejercicio2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

class SimboloNuloException extends Exception {
    public SimboloNuloException(String mensaje) {
        super(mensaje);
    }
}

class SimboloNoEncontradoException extends Exception {
    public SimboloNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}

class CodigoAsciiInvalidoException extends Exception {
    public CodigoAsciiInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class Vendedor {
    String nombre;
    String apellidos;
    int edad = 17;

    Vendedor(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    String obtenerResumen() {
        return "Nombre del vendedor = " + nombre + "\n"
                + "Apellidos del vendedor = " + apellidos + "\n"
                + "Edad del vendedor = " + edad;
    }

    void verificarEdad(int edad) {
        if (edad < 18) {
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 años.");
        }
        if (edad >= 0 && edad < 120) {
            this.edad = edad;
        } else {
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120.");
        }
    }
}

class TablaASCII {
    private final Map<String, Integer> tabla;

    TablaASCII() {
        this.tabla = new LinkedHashMap<>();
        for (int codigo = 32; codigo <= 126; codigo++) {
            tabla.put(String.valueOf((char) codigo), codigo);
        }
    }

    int get(String simbolo) throws SimboloNuloException, SimboloNoEncontradoException {
        if (simbolo == null || simbolo.isEmpty()) {
            throw new SimboloNuloException("El símbolo no puede ser nulo ni vacío.");
        }
        if (!tabla.containsKey(simbolo)) {
            throw new SimboloNoEncontradoException("El símbolo '" + simbolo + "' no existe en la tabla ASCII.");
        }
        return tabla.get(simbolo);
    }

    void set(String simbolo, int numero) throws SimboloNuloException, CodigoAsciiInvalidoException {
        if (simbolo == null || simbolo.isEmpty()) {
            throw new SimboloNuloException("El símbolo no puede ser nulo ni vacío.");
        }
        if (numero < 0 || numero > 127) {
            throw new CodigoAsciiInvalidoException("El valor ASCII debe estar entre 0 y 127.");
        }
        tabla.put(simbolo, numero);
    }

    Map<String, Integer> obtenerTodos() {
        return tabla;
    }
}

public class VentanaEjercicio2 extends JFrame {
    private final JTextField txtNombre;
    private final JTextField txtApellidos;
    private final JTextField txtEdad;
    private final JTextArea txtResultadoVendedor;

    private final TablaASCII tablaASCII;
    private final JTextField txtSimbolo;
    private final JTextField txtNumero;
    private final JLabel lblEstadoAscii;
    private final DefaultTableModel modeloTabla;

    public VentanaEjercicio2() {
        this.tablaASCII = new TablaASCII();

        setTitle("Ejercicio 2 - Vendedor y Tabla ASCII");
        setSize(720, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane();

        JPanel panelVendedor = new JPanel(new BorderLayout(10, 10));
        panelVendedor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel camposVendedor = new JPanel(new GridLayout(4, 2, 8, 8));
        camposVendedor.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        camposVendedor.add(txtNombre);

        camposVendedor.add(new JLabel("Apellidos:"));
        txtApellidos = new JTextField();
        camposVendedor.add(txtApellidos);

        camposVendedor.add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        camposVendedor.add(txtEdad);

        JButton btnRegistrar = new JButton("Registrar vendedor");
        JButton btnLimpiarVendedor = new JButton("Limpiar");
        camposVendedor.add(btnRegistrar);
        camposVendedor.add(btnLimpiarVendedor);

        txtResultadoVendedor = new JTextArea();
        txtResultadoVendedor.setEditable(false);

        panelVendedor.add(camposVendedor, BorderLayout.NORTH);
        panelVendedor.add(new JScrollPane(txtResultadoVendedor), BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> registrarVendedor());
        btnLimpiarVendedor.addActionListener(e -> {
            txtNombre.setText("");
            txtApellidos.setText("");
            txtEdad.setText("");
            txtResultadoVendedor.setText("");
        });

        JPanel panelAscii = new JPanel(new BorderLayout(10, 10));
        panelAscii.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel controlesAscii = new JPanel(new GridLayout(3, 2, 8, 8));
        controlesAscii.add(new JLabel("Símbolo (String):"));
        txtSimbolo = new JTextField();
        controlesAscii.add(txtSimbolo);

        controlesAscii.add(new JLabel("Número ASCII (int):"));
        txtNumero = new JTextField();
        controlesAscii.add(txtNumero);

        JButton btnGet = new JButton("get(simbolo)");
        JButton btnSet = new JButton("set(simbolo, numero)");
        controlesAscii.add(btnGet);
        controlesAscii.add(btnSet);

        modeloTabla = new DefaultTableModel(new Object[]{"Símbolo", "Valor ASCII"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tablaVisual = new JTable(modeloTabla);
        cargarTabla();

        lblEstadoAscii = new JLabel("Listo para operar con la tabla ASCII.");

        panelAscii.add(controlesAscii, BorderLayout.NORTH);
        panelAscii.add(new JScrollPane(tablaVisual), BorderLayout.CENTER);
        panelAscii.add(lblEstadoAscii, BorderLayout.SOUTH);

        btnGet.addActionListener(e -> ejecutarGet());
        btnSet.addActionListener(e -> ejecutarSet());

        pestanas.addTab("Vendedor", panelVendedor);
        pestanas.addTab("Tabla ASCII", panelAscii);
        add(pestanas);
    }

    private void registrarVendedor() {
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String textoEdad = txtEdad.getText().trim();

        try {
            if (nombre.isEmpty() || apellidos.isEmpty()) {
                throw new IllegalArgumentException("Debe ingresar nombre y apellidos.");
            }
            int edad = Integer.parseInt(textoEdad);

            Vendedor vendedor = new Vendedor(nombre, apellidos);
            vendedor.verificarEdad(edad);
            txtResultadoVendedor.setText(vendedor.obtenerResumen());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Error", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ejecutarGet() {
        String raw = txtSimbolo.getText();
        String simbolo = raw.isEmpty() ? null : raw;
        try {
            int valor = tablaASCII.get(simbolo);
            txtNumero.setText(String.valueOf(valor));
            lblEstadoAscii.setText("get(\"" + simbolo + "\") -> " + valor);
        } catch (SimboloNuloException | SimboloNoEncontradoException ex) {
            lblEstadoAscii.setText("Error: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Excepción", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void ejecutarSet() {
        String raw = txtSimbolo.getText();
        String simbolo = raw.isEmpty() ? null : raw;
        try {
            if (txtNumero.getText().trim().isEmpty()) {
                throw new NumberFormatException("El número ASCII está vacío.");
            }
            int numero = Integer.parseInt(txtNumero.getText().trim());
            tablaASCII.set(simbolo, numero);
            cargarTabla();
            lblEstadoAscii.setText("set(\"" + simbolo + "\", " + numero + ") actualizado.");
        } catch (NumberFormatException ex) {
            lblEstadoAscii.setText("Error: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de formato", JOptionPane.WARNING_MESSAGE);
        } catch (SimboloNuloException | CodigoAsciiInvalidoException ex) {
            lblEstadoAscii.setText("Error: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Excepción", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Map.Entry<String, Integer> entry : tablaASCII.obtenerTodos().entrySet()) {
            modeloTabla.addRow(new Object[]{entry.getKey(), entry.getValue()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEjercicio2().setVisible(true));
    }
}