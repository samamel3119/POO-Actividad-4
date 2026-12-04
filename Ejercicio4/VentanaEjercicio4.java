package Ejercicio4;

import javax.swing.*;
import java.awt.*;

public class VentanaEjercicio4 extends JFrame {
    private final JTextField campoEquipo = new JTextField(12);
    private final JTextField campoUniversidad = new JTextField(12);
    private final JTextField campoLenguaje = new JTextField(10);
    private final JTextField campoNombreProg = new JTextField(12);
    private final JTextField campoApellidoProg = new JTextField(12);

    private final JPasswordField campoPassword = new JPasswordField(14);
    private final JPasswordField campoConfirmar = new JPasswordField(14);

    private final JTextArea registro = new JTextArea();
    private EquipoMaratonProgramacion equipo;

    public VentanaEjercicio4() {
        setTitle("Ejercicio 4 - Maratón y Contraseña");
        setSize(820, 560);
        setMinimumSize(new Dimension(780, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane();

        JPanel panelEquipo = new JPanel(new BorderLayout(10, 10));
        panelEquipo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formularios = new JPanel(new GridLayout(2, 1, 8, 8));

        JPanel datosEquipo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        datosEquipo.setBorder(BorderFactory.createTitledBorder("Datos del equipo"));
        datosEquipo.add(new JLabel("Equipo:"));
        datosEquipo.add(campoEquipo);
        datosEquipo.add(new JLabel("Universidad:"));
        datosEquipo.add(campoUniversidad);
        datosEquipo.add(new JLabel("Lenguaje:"));
        datosEquipo.add(campoLenguaje);
        JButton btnCrearEquipo = new JButton("Crear equipo");
        datosEquipo.add(btnCrearEquipo);
        formularios.add(datosEquipo);

        JPanel datosIntegrante = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        datosIntegrante.setBorder(BorderFactory.createTitledBorder("Agregar programador (máx. 3)"));
        datosIntegrante.add(new JLabel("Nombre:"));
        datosIntegrante.add(campoNombreProg);
        datosIntegrante.add(new JLabel("Apellidos:"));
        datosIntegrante.add(campoApellidoProg);
        JButton btnAgregarProg = new JButton("Añadir integrante");
        datosIntegrante.add(btnAgregarProg);
        formularios.add(datosIntegrante);

        panelEquipo.add(formularios, BorderLayout.NORTH);

        registro.setEditable(false);
        panelEquipo.add(new JScrollPane(registro), BorderLayout.CENTER);

        btnCrearEquipo.addActionListener(e -> {
            try {
                String nom = campoEquipo.getText().trim();
                String uni = campoUniversidad.getText().trim();
                String len = campoLenguaje.getText().trim();
                EquipoMaratonProgramacion.validarCampo(nom);
                EquipoMaratonProgramacion.validarCampo(uni);
                EquipoMaratonProgramacion.validarCampo(len);

                equipo = new EquipoMaratonProgramacion(nom, uni, len);
                registro.append("Equipo creado: " + nom + " (" + uni + ", " + len + ")\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnAgregarProg.addActionListener(e -> {
            try {
                if (equipo == null) {
                    throw new Exception("Primero debes crear el equipo.");
                }
                String nom = campoNombreProg.getText().trim();
                String ape = campoApellidoProg.getText().trim();
                EquipoMaratonProgramacion.validarCampo(nom);
                EquipoMaratonProgramacion.validarCampo(ape);

                Programador prog = new Programador(nom, ape);
                equipo.añadir(prog);
                registro.append("Integrante " + equipo.tamañoEquipo + "/3 añadido: " + prog + "\n");
                campoNombreProg.setText("");
                campoApellidoProg.setText("");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        JPanel panelPassword = new JPanel(new GridBagLayout());
        panelPassword.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelPassword.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        panelPassword.add(campoPassword, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelPassword.add(new JLabel("Confirmar contraseña:"), gbc);
        gbc.gridx = 1;
        panelPassword.add(campoConfirmar, gbc);

        JButton btnValidarPass = new JButton("Validar contraseña");
        JButton btnLimpiarPass = new JButton("Limpiar");
        JPanel botonesPass = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        botonesPass.add(btnValidarPass);
        botonesPass.add(btnLimpiarPass);

        gbc.gridx = 1;
        gbc.gridy = 2;
        panelPassword.add(botonesPass, gbc);

        JTextArea requisitos = new JTextArea(
                "Requisitos:\n"
                        + "- Mínimo 8 caracteres\n"
                        + "- Sin espacios en blanco\n"
                        + "- Al menos un carácter, una mayúscula, un número y un carácter especial\n"
                        + "- Debe coincidir con la confirmación"
        );
        requisitos.setEditable(false);
        requisitos.setOpaque(false);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelPassword.add(requisitos, gbc);

        btnValidarPass.addActionListener(e -> {
            try {
                String p1 = new String(campoPassword.getPassword());
                String p2 = new String(campoConfirmar.getPassword());
                EquipoMaratonProgramacion.validarContraseña(p1, p2);
                JOptionPane.showMessageDialog(this, "Contraseña válida y confirmada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                registro.append("Contraseña validada correctamente.\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnLimpiarPass.addActionListener(e -> {
            campoPassword.setText("");
            campoConfirmar.setText("");
        });

        pestanas.addTab("Equipo Maratón", panelEquipo);
        pestanas.addTab("Validar Contraseña", panelPassword);
        add(pestanas);
    }

    private void mostrarError(Exception ex) {
        registro.append("Error: " + ex.getMessage() + "\n");
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEjercicio4().setVisible(true));
    }
}
