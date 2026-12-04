package Ejercicio5;

import javax.swing.*;
import java.awt.*;
import java.io.*;

class LectorArchivo {
    String leerContenido(String rutaArchivo) throws IOException {
        if (rutaArchivo == null || rutaArchivo.trim().isEmpty()) {
            throw new IOException("La ruta o nombre del archivo no puede estar vacío.");
        }
        StringBuilder contenido = new StringBuilder();
        try (FileInputStream archivo = new FileInputStream(rutaArchivo.trim());
             InputStreamReader conversor = new InputStreamReader(archivo);
             BufferedReader filtro = new BufferedReader(conversor)) {
            String linea = filtro.readLine();
            while (linea != null) {
                contenido.append(linea).append("\n");
                linea = filtro.readLine();
            }
        }
        return contenido.toString();
    }

    String leerContenidoEnMayusculas(String rutaArchivo) throws IOException {
        return leerContenido(rutaArchivo).toUpperCase();
    }
}

public class VentanaEjercicio5 extends JFrame {
    private final LectorArchivo lector = new LectorArchivo();
    private final JTextField campoArchivo = new JTextField(32);
    private final JTextArea areaContenido = new JTextArea();

    public VentanaEjercicio5() {
        setTitle("Ejercicio 5 - Lectura de Archivos");
        setSize(720, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        panelSuperior.add(new JLabel("Archivo:"));
        panelSuperior.add(campoArchivo);

        JButton btnExaminar = new JButton("Examinar");
        JButton btnMostrar = new JButton("Mostrar contenido");
        JButton btnMayusculas = new JButton("Mostrar en mayúsculas");
        JButton btnLimpiar = new JButton("Limpiar");

        panelSuperior.add(btnExaminar);
        panelSuperior.add(btnMostrar);
        panelSuperior.add(btnMayusculas);
        panelSuperior.add(btnLimpiar);

        add(panelSuperior, BorderLayout.NORTH);

        areaContenido.setEditable(false);
        areaContenido.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(new JScrollPane(areaContenido), BorderLayout.CENTER);

        btnExaminar.addActionListener(e -> {
            JFileChooser selector = new JFileChooser();
            if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                campoArchivo.setText(selector.getSelectedFile().getAbsolutePath());
            }
        });

        btnMostrar.addActionListener(e -> {
            try {
                String texto = lector.leerContenido(campoArchivo.getText());
                areaContenido.setText(texto);
            } catch (IOException ex) {
                mostrarError("No se pudo leer el archivo. (" + ex.getMessage() + ")");
            }
        });

        btnMayusculas.addActionListener(e -> {
            try {
                String texto = lector.leerContenidoEnMayusculas(campoArchivo.getText());
                areaContenido.setText(texto);
            } catch (IOException ex) {
                mostrarError("No se pudo leer el archivo. (" + ex.getMessage() + ")");
            }
        });

        btnLimpiar.addActionListener(e -> areaContenido.setText(""));
    }

    private void mostrarError(String mensaje) {
        areaContenido.setText(mensaje + "\n");
        JOptionPane.showMessageDialog(this, mensaje, "Error de E/S", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEjercicio5().setVisible(true));
    }
}
