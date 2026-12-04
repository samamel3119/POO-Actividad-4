package Ejercicio3;

import javax.swing.*;
import java.awt.*;

class CalculosNumericos {
    static double calcularLogaritmoNeperiano(double valor) {
        if (valor <= 0) {
            throw new ArithmeticException("El logaritmo solo está definido para números mayores que 0.");
        }
        return Math.log(valor);
    }

    static double calcularRaizCuadrada(double valor) {
        if (valor < 0) {
            throw new ArithmeticException("La raíz cuadrada real requiere un número mayor o igual a 0.");
        }
        return Math.sqrt(valor);
    }

    static double calcularPendienteRecta(double x1, double y1, double x2, double y2) {
        if (x2 == x1) {
            throw new ArithmeticException("No se puede calcular la pendiente porque x1 y x2 son iguales (división por cero).");
        }
        return (y2 - y1) / (x2 - x1);
    }

    static String calcularPuntoMedio(double x1, double y1, double x2, double y2) {
        double xm = (x1 + x2) / 2.0;
        double ym = (y1 + y2) / 2.0;
        return "(" + xm + ", " + ym + ")";
    }

    static String calcularRaicesCuadratica(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Si 'a' es 0, no es una ecuación cuadrática.");
        }
        double disc = b * b - 4 * a * c;
        if (disc < 0) {
            throw new ArithmeticException("El discriminante es negativo (" + disc + "), no hay raíces reales.");
        }
        if (disc == 0) {
            double x = -b / (2 * a);
            return "Raíz doble: x = " + x;
        }
        double raiz = Math.sqrt(disc);
        double x1 = (-b + raiz) / (2 * a);
        double x2 = (-b - raiz) / (2 * a);
        return "x1 = " + x1 + ", x2 = " + x2;
    }

    static String convertirBase10ABase(int numero, int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("La base debe estar entre 2 y 36.");
        }
        if (numero == 0) {
            return "0";
        }
        String digitos = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        boolean esNegativo = numero < 0;
        int n = Math.abs(numero);
        StringBuilder sb = new StringBuilder();

        while (n > 0) {
            sb.append(digitos.charAt(n % base));
            n /= base;
        }
        if (esNegativo) {
            sb.append('-');
        }
        return sb.reverse().toString();
    }
}

public class VentanaEjercicio3 extends JFrame {
    private final JTextField campoValor = new JTextField(8);
    private final JTextField campoX1 = new JTextField(5);
    private final JTextField campoY1 = new JTextField(5);
    private final JTextField campoX2 = new JTextField(5);
    private final JTextField campoY2 = new JTextField(5);
    private final JTextField campoA = new JTextField(6);
    private final JTextField campoB = new JTextField(6);
    private final JTextField campoC = new JTextField(6);
    private final JTextField campoNumero = new JTextField(8);
    private final JTextField campoBase = new JTextField(5);
    private final JTextArea consola = new JTextArea();

    public VentanaEjercicio3() {
        setTitle("Ejercicio 3 - Cálculos Numéricos");
        setSize(740, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelEntradas = new JPanel(new GridLayout(4, 1, 5, 5));
        panelEntradas.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel filaLogRaiz = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnLn = new JButton("Logaritmo natural");
        JButton btnRaiz = new JButton("Raíz cuadrada");
        filaLogRaiz.add(new JLabel("Valor:"));
        filaLogRaiz.add(campoValor);
        filaLogRaiz.add(btnLn);
        filaLogRaiz.add(btnRaiz);
        panelEntradas.add(filaLogRaiz);

        JPanel filaRecta = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnPendiente = new JButton("Pendiente");
        JButton btnPuntoMedio = new JButton("Punto medio");
        filaRecta.add(new JLabel("x1:"));
        filaRecta.add(campoX1);
        filaRecta.add(new JLabel("y1:"));
        filaRecta.add(campoY1);
        filaRecta.add(new JLabel("x2:"));
        filaRecta.add(campoX2);
        filaRecta.add(new JLabel("y2:"));
        filaRecta.add(campoY2);
        filaRecta.add(btnPendiente);
        filaRecta.add(btnPuntoMedio);
        panelEntradas.add(filaRecta);

        JPanel filaCuadratica = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCuadratica = new JButton("Raíces cuadráticas");
        filaCuadratica.add(new JLabel("a:"));
        filaCuadratica.add(campoA);
        filaCuadratica.add(new JLabel("b:"));
        filaCuadratica.add(campoB);
        filaCuadratica.add(new JLabel("c:"));
        filaCuadratica.add(campoC);
        filaCuadratica.add(btnCuadratica);
        panelEntradas.add(filaCuadratica);

        JPanel filaBase = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnConvertir = new JButton("Convertir base");
        JButton btnLimpiar = new JButton("Limpiar");
        filaBase.add(new JLabel("Número (base 10):"));
        filaBase.add(campoNumero);
        filaBase.add(new JLabel("Base b:"));
        filaBase.add(campoBase);
        filaBase.add(btnConvertir);
        filaBase.add(btnLimpiar);
        panelEntradas.add(filaBase);

        add(panelEntradas, BorderLayout.NORTH);

        consola.setEditable(false);
        add(new JScrollPane(consola), BorderLayout.CENTER);

        btnLn.addActionListener(e -> {
            try {
                double v = leerDecimal(campoValor, "valor");
                consola.append("ln(" + v + ") = " + CalculosNumericos.calcularLogaritmoNeperiano(v) + "\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnRaiz.addActionListener(e -> {
            try {
                double v = leerDecimal(campoValor, "valor");
                consola.append("sqrt(" + v + ") = " + CalculosNumericos.calcularRaizCuadrada(v) + "\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnPendiente.addActionListener(e -> {
            try {
                double x1 = leerDecimal(campoX1, "x1");
                double y1 = leerDecimal(campoY1, "y1");
                double x2 = leerDecimal(campoX2, "x2");
                double y2 = leerDecimal(campoY2, "y2");
                consola.append("Pendiente = " + CalculosNumericos.calcularPendienteRecta(x1, y1, x2, y2) + "\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnPuntoMedio.addActionListener(e -> {
            try {
                double x1 = leerDecimal(campoX1, "x1");
                double y1 = leerDecimal(campoY1, "y1");
                double x2 = leerDecimal(campoX2, "x2");
                double y2 = leerDecimal(campoY2, "y2");
                consola.append("Punto medio = " + CalculosNumericos.calcularPuntoMedio(x1, y1, x2, y2) + "\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnCuadratica.addActionListener(e -> {
            try {
                double a = leerDecimal(campoA, "a");
                double b = leerDecimal(campoB, "b");
                double c = leerDecimal(campoC, "c");
                consola.append("Raíces -> " + CalculosNumericos.calcularRaicesCuadratica(a, b, c) + "\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnConvertir.addActionListener(e -> {
            try {
                int num = leerEntero(campoNumero, "número");
                int base = leerEntero(campoBase, "base");
                consola.append(num + " en base " + base + " = " + CalculosNumericos.convertirBase10ABase(num, base) + "\n");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        btnLimpiar.addActionListener(e -> consola.setText(""));
    }

    private double leerDecimal(JTextField campo, String etiqueta) {
        String txt = campo.getText().trim();
        if (txt.isEmpty()) {
            throw new IllegalArgumentException("Falta ingresar " + etiqueta + ".");
        }
        return Double.parseDouble(txt);
    }

    private int leerEntero(JTextField campo, String etiqueta) {
        String txt = campo.getText().trim();
        if (txt.isEmpty()) {
            throw new IllegalArgumentException("Falta ingresar " + etiqueta + ".");
        }
        return Integer.parseInt(txt);
    }

    private void mostrarError(Exception ex) {
        consola.append("Error (" + ex.getClass().getSimpleName() + "): " + ex.getMessage() + "\n");
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEjercicio3().setVisible(true));
    }
}
