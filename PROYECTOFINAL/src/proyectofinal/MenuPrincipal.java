
package proyectofinal;

import java.awt.*;
import javax.swing.*;

public class MenuPrincipal extends JFrame {

    private JPanel contentPane;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            MenuPrincipal ventana = new MenuPrincipal();
            ventana.setVisible(true);

        });
    }

    public MenuPrincipal() {

        setTitle("PROYECTO FINAL");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        // Barra de menú

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // Menú Laboratorios

        JMenu mnLaboratorios = new JMenu("Laboratorios");
        menuBar.add(mnLaboratorios);

        JMenuItem btnLab1 = new JMenuItem("Laboratorio1");
        mnLaboratorios.add(btnLab1);

        JMenuItem btnLab2 = new JMenuItem("Laboratorio2");
        mnLaboratorios.add(btnLab2);

        JMenuItem btnLab3 = new JMenuItem("Laboratorio3");
        mnLaboratorios.add(btnLab3);

        // Menú Herramientas

        JMenu mnHerramientas = new JMenu("Herramientas");
        menuBar.add(mnHerramientas);

        JMenuItem btnCalculadora = new JMenuItem("Calculadora");
        mnHerramientas.add(btnCalculadora);

        // Menú Salir

        JMenu mnSalir = new JMenu("Salir");
        menuBar.add(mnSalir);

        JMenuItem btnSalir = new JMenuItem("Cerrar programa");
        mnSalir.add(btnSalir);

        // Panel principal

        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(238, 238, 238));

        setContentPane(contentPane);

        // Nombres de los integrantes

        JLabel lblGrupo = new JLabel("GRUPO");
        lblGrupo.setFont(new Font("Arial", Font.BOLD, 22));
        lblGrupo.setBounds(190, 165, 120, 40);
        contentPane.add(lblGrupo);

        JLabel lblAbel = new JLabel("ABEL CARRANZA");
        lblAbel.setFont(new Font("Arial", Font.BOLD, 20));
        lblAbel.setBounds(340, 140, 350, 40);
        contentPane.add(lblAbel);

        JLabel lblWendy = new JLabel("WENDY GUTIERREZ");
        lblWendy.setFont(new Font("Arial", Font.BOLD, 20));
        lblWendy.setBounds(340, 190, 350, 40);
        contentPane.add(lblWendy);

        // EVENTO LABORATORIO 1

        btnLab1.addActionListener(e -> {

            try {
                Laboratorio1 lab1 = new Laboratorio1();
                lab1.setVisible(true);

            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        // EVENTO LABORATORIO 2

        btnLab2.addActionListener(e -> {

            try {
                Laboratorio2 lab2 = new Laboratorio2();
                lab2.setVisible(true);

            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        // EVENTO LABORATORIO 3

        btnLab3.addActionListener(e -> {

            try {
                Laboratorio3 lab3 = new Laboratorio3();
                lab3.setVisible(true);

            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        // EVENTO CALCULADORA

        btnCalculadora.addActionListener(e -> {

            try {
                Calculadora calculadora = new Calculadora();
                calculadora.setVisible(true);

            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        // EVENTO SALIR

        btnSalir.addActionListener(e -> {
            System.exit(0);
        });
    }

    // Mostrar errores

    private void mostrarError(Exception ex) {

        JOptionPane.showMessageDialog(
            this,
            ex.toString(),
            "Error al abrir la ventana",
            JOptionPane.ERROR_MESSAGE
        );

        ex.printStackTrace();
    }
}
