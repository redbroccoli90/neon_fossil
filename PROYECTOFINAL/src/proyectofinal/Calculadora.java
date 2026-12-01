
package proyectofinal;

import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import javax.swing.*;

public class Calculadora extends JFrame {

    private JPanel contentPane;
    private JTextField pantalla;
    private String expresion = "";
    private boolean resultadoMostrado = false;

    public Calculadora() {

        setTitle("Calculadora");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 470, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(238, 238, 238));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Pantalla

        pantalla = new JTextField();
        pantalla.setText("0");
        pantalla.setFont(new Font("Arial", Font.BOLD, 26));
        pantalla.setHorizontalAlignment(SwingConstants.RIGHT);
        pantalla.setForeground(Color.BLACK);
        pantalla.setBackground(Color.WHITE);
        pantalla.setEditable(false);
        pantalla.setOpaque(true);
        pantalla.setBounds(40, 35, 375, 50);
        contentPane.add(pantalla);

        // Colores

        Color azul = new Color(0, 0, 255);
        Color gris = new Color(60, 60, 60);

        // PRIMERA FILA

        JButton btnAbrir = new JButton("(");
        btnAbrir.setBounds(40, 110, 55, 40);
        contentPane.add(btnAbrir);
        configurarBoton(btnAbrir, gris);

        JButton btn7 = new JButton("7");
        btn7.setBounds(104, 110, 55, 40);
        contentPane.add(btn7);
        configurarBoton(btn7, azul);

        JButton btn8 = new JButton("8");
        btn8.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	}
        });
        btn8.setBounds(168, 110, 55, 40);
        contentPane.add(btn8);
        configurarBoton(btn8, azul);

        JButton btn9 = new JButton("9");
        btn9.setBounds(232, 110, 55, 40);
        contentPane.add(btn9);
        configurarBoton(btn9, azul);

        JButton btnDivision = new JButton("÷");
        btnDivision.setBounds(296, 110, 55, 40);
        contentPane.add(btnDivision);
        configurarBoton(btnDivision, gris);

        JButton btnPorcentaje = new JButton("%");
        btnPorcentaje.setBounds(360, 110, 55, 40);
        contentPane.add(btnPorcentaje);
        configurarBoton(btnPorcentaje, gris);

        // SEGUNDA FILA

        JButton btnCerrar = new JButton(")");
        btnCerrar.setBounds(40, 160, 55, 40);
        contentPane.add(btnCerrar);
        configurarBoton(btnCerrar, gris);

        JButton btn4 = new JButton("4");
        btn4.setBounds(104, 160, 55, 40);
        contentPane.add(btn4);
        configurarBoton(btn4, azul);

        JButton btn5 = new JButton("5");
        btn5.setBounds(168, 160, 55, 40);
        contentPane.add(btn5);
        configurarBoton(btn5, azul);

        JButton btn6 = new JButton("6");
        btn6.setBounds(232, 160, 55, 40);
        contentPane.add(btn6);
        configurarBoton(btn6, azul);

        JButton btnMultiplicar = new JButton("×");
        btnMultiplicar.setBounds(296, 160, 55, 40);
        contentPane.add(btnMultiplicar);
        configurarBoton(btnMultiplicar, gris);

        JButton btnResta = new JButton("-");
        btnResta.setBounds(360, 160, 55, 40);
        contentPane.add(btnResta);
        configurarBoton(btnResta, gris);

        // TERCERA FILA

        JButton btnRaiz = new JButton("√");
        btnRaiz.setBounds(40, 210, 55, 40);
        contentPane.add(btnRaiz);
        configurarBoton(btnRaiz, gris);

        JButton btn1 = new JButton("1");
        btn1.setBounds(104, 210, 55, 40);
        contentPane.add(btn1);
        configurarBoton(btn1, azul);

        JButton btn2 = new JButton("2");
        btn2.setBounds(168, 210, 55, 40);
        contentPane.add(btn2);
        configurarBoton(btn2, azul);

        JButton btn3 = new JButton("3");
        btn3.setBounds(232, 210, 55, 40);
        contentPane.add(btn3);
        configurarBoton(btn3, azul);

        JButton btnSuma = new JButton("+");
        btnSuma.setBounds(296, 210, 55, 90);
        contentPane.add(btnSuma);
        configurarBoton(btnSuma, gris);

        JButton btnIgual = new JButton("=");
        btnIgual.setBounds(360, 210, 55, 90);
        contentPane.add(btnIgual);
        configurarBoton(btnIgual, Color.BLACK);

        // CUARTA FILA

        JButton btnLimpiar = new JButton("C");
        btnLimpiar.setBounds(40, 260, 55, 40);
        contentPane.add(btnLimpiar);
        configurarBoton(btnLimpiar, Color.RED);

        JButton btn0 = new JButton("0");
        btn0.setBounds(104, 260, 55, 40);
        contentPane.add(btn0);
        configurarBoton(btn0, azul);

        JButton btn00 = new JButton("00");
        btn00.setBounds(168, 260, 55, 40);
        contentPane.add(btn00);
        configurarBoton(btn00, azul);

        JButton btnPunto = new JButton(".");
        btnPunto.setBounds(232, 260, 55, 40);
        contentPane.add(btnPunto);
        configurarBoton(btnPunto, azul);

        // NOMBRES DE LOS INTEGRANTES

        JLabel lblIntegrantes = new JLabel(
                "Abel Carranza - Wendy Gutierrez");

        lblIntegrantes.setFont(
                new Font("Arial", Font.BOLD, 13));

        lblIntegrantes.setForeground(Color.BLACK);
        lblIntegrantes.setHorizontalAlignment(
                SwingConstants.CENTER);

        lblIntegrantes.setBounds(20, 325, 420, 25);
        contentPane.add(lblIntegrantes);
    }

    // CONFIGURACIÓN VISUAL DE LOS BOTONES

    private void configurarBoton(JButton boton, Color color) {

        boton.setUI(
            new javax.swing.plaf.basic.BasicButtonUI()
        );

        boton.setBackground(color);
        boton.setForeground(Color.WHITE);

        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);

        boton.setFont(new Font("Arial", Font.BOLD, 18));
        boton.setMargin(new Insets(0, 0, 0, 0));

        boton.setHorizontalAlignment(SwingConstants.CENTER);
        boton.setVerticalAlignment(SwingConstants.CENTER);

        boton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        boton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                procesarBoton(boton.getText());
            }
        });
    }

    // FUNCIONAMIENTO DE LOS BOTONES

    private void procesarBoton(String boton) {

        // Limpiar pantalla

        if (boton.equals("C")) {

            expresion = "";
            resultadoMostrado = false;
            pantalla.setText("0");
            return;
        }

        // Calcular resultado

        if (boton.equals("=")) {

            try {

                double resultado = evaluar(expresion);

                if (!Double.isFinite(resultado)) {
                    throw new ArithmeticException();
                }

                expresion = BigDecimal.valueOf(resultado)
                        .stripTrailingZeros()
                        .toPlainString();

                pantalla.setText(expresion);
                resultadoMostrado = true;

            } catch (Exception e) {

                pantalla.setText("Error");
                expresion = "";
                resultadoMostrado = false;
            }

            return;
        }

        // Comenzar una nueva operación

        if (resultadoMostrado) {

            if (boton.matches("[0-9]+")
                    || boton.equals(".")
                    || boton.equals("(")
                    || boton.equals("√")) {

                expresion = "";
            }

            resultadoMostrado = false;
        }

        // Raíz cuadrada

        if (boton.equals("√")) {

            expresion += "√(";

        } else {

            expresion += boton;
        }

        pantalla.setText(expresion);
    }

    // EVALUADOR DE OPERACIONES MATEMÁTICAS

    private double evaluar(String operacion) {

        final String texto = operacion
                .replace("×", "*")
                .replace("÷", "/")
                .replace(" ", "");

        return new Object() {

            int posicion = -1;
            int caracter;

            void siguiente() {

                posicion++;

                caracter = posicion < texto.length()
                        ? texto.charAt(posicion)
                        : -1;
            }

            boolean aceptar(int esperado) {

                while (caracter == ' ') {
                    siguiente();
                }

                if (caracter == esperado) {

                    siguiente();
                    return true;
                }

                return false;
            }

            double calcular() {

                siguiente();

                double resultado = expresion();

                if (posicion < texto.length()) {

                    throw new RuntimeException(
                            "Expresión inválida");
                }

                return resultado;
            }

            // SUMA Y RESTA

            double expresion() {

                double valor = termino();

                while (true) {

                    if (aceptar('+')) {

                        valor += termino();

                    } else if (aceptar('-')) {

                        valor -= termino();

                    } else {

                        return valor;
                    }
                }
            }

            // MULTIPLICACIÓN Y DIVISIÓN

            double termino() {

                double valor = factor();

                while (true) {

                    if (aceptar('*')) {

                        valor *= factor();

                    } else if (aceptar('/')) {

                        double divisor = factor();

                        if (divisor == 0) {

                            throw new ArithmeticException(
                                    "División entre cero");
                        }

                        valor /= divisor;

                    } else {

                        return valor;
                    }
                }
            }

            // RAÍZ, PORCENTAJE Y PARÉNTESIS

            double factor() {

                if (aceptar('+')) {
                    return factor();
                }

                if (aceptar('-')) {
                    return -factor();
                }

                double valor;
                int inicio = posicion;

                if (aceptar('(')) {

                    valor = expresion();

                    if (!aceptar(')')) {

                        throw new RuntimeException(
                                "Falta cerrar paréntesis");
                    }

                } else if (aceptar('√')) {

                    valor = Math.sqrt(factor());

                } else if (
                        (caracter >= '0' && caracter <= '9')
                        || caracter == '.') {

                    while (
                            (caracter >= '0' && caracter <= '9')
                            || caracter == '.') {

                        siguiente();
                    }

                    valor = Double.parseDouble(
                            texto.substring(inicio, posicion));

                } else {

                    throw new RuntimeException(
                            "Operación inválida");
                }

                while (aceptar('%')) {

                    valor /= 100;
                }

                return valor;
            }

        }.calcular();
    }

    // EJECUTAR LA CALCULADORA INDIVIDUALMENTE

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    Calculadora frame = new Calculadora();
                    frame.setVisible(true);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });
    }
}
