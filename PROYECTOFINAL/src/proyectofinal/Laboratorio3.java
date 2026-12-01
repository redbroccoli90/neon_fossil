
package proyectofinal;

import java.awt.*;
import javax.swing.*;

public class Laboratorio3 extends JFrame {

    private JTextField parcial1;
    private JTextField parcial2;
    private JTextField laboratorios;
    private JTextField proyecto;
    private JTextField resultado;

    public Laboratorio3() {

        setTitle("Laboratorio 3 - Promedio Ponderado");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        setContentPane(panel);

        JLabel titulo = new JLabel("PROMEDIO PONDERADO");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBounds(110, 20, 350, 30);
        panel.add(titulo);

        JLabel lblParcial1 = new JLabel("Parcial 1 (30%):");
        lblParcial1.setBounds(40, 70, 160, 25);
        panel.add(lblParcial1);

        parcial1 = new JTextField();
        parcial1.setBounds(220, 70, 200, 25);
        panel.add(parcial1);

        JLabel lblParcial2 = new JLabel("Parcial 2 (30%):");
        lblParcial2.setBounds(40, 110, 160, 25);
        panel.add(lblParcial2);

        parcial2 = new JTextField();
        parcial2.setBounds(220, 110, 200, 25);
        panel.add(parcial2);

        JLabel lblLaboratorios = new JLabel("Laboratorios (20%):");
        lblLaboratorios.setBounds(40, 150, 160, 25);
        panel.add(lblLaboratorios);

        laboratorios = new JTextField();
        laboratorios.setBounds(220, 150, 200, 25);
        panel.add(laboratorios);

        JLabel lblProyecto = new JLabel("Proyecto final (20%):");
        lblProyecto.setBounds(40, 190, 170, 25);
        panel.add(lblProyecto);

        proyecto = new JTextField();
        proyecto.setBounds(220, 190, 200, 25);
        panel.add(proyecto);

        JLabel lblResultado = new JLabel("Nota final:");
        lblResultado.setBounds(40, 240, 160, 25);
        panel.add(lblResultado);

        resultado = new JTextField();
        resultado.setEditable(false);
        resultado.setBounds(220, 240, 200, 25);
        panel.add(resultado);

        JButton calcular = new JButton("Calcular");
        calcular.setBounds(40, 310, 120, 30);
        panel.add(calcular);

        JButton limpiar = new JButton("Limpiar");
        limpiar.setBounds(180, 310, 120, 30);
        panel.add(limpiar);

        JButton regresar = new JButton("Regresar");
        regresar.setBounds(320, 310, 120, 30);
        panel.add(regresar);

        calcular.addActionListener(e -> calcularNota());

        limpiar.addActionListener(e -> {
            parcial1.setText("");
            parcial2.setText("");
            laboratorios.setText("");
            proyecto.setText("");
            resultado.setText("");
        });

        regresar.addActionListener(e -> dispose());
    }

    private void calcularNota() {

        try {
            double p1 = Double.parseDouble(parcial1.getText());
            double p2 = Double.parseDouble(parcial2.getText());
            double lab = Double.parseDouble(laboratorios.getText());
            double pro = Double.parseDouble(proyecto.getText());

            if (p1 < 0 || p1 > 100 ||
                p2 < 0 || p2 > 100 ||
                lab < 0 || lab > 100 ||
                pro < 0 || pro > 100) {

                JOptionPane.showMessageDialog(
                    this, "Las notas deben estar entre 0 y 100.");
                return;
            }

            double promedio = (p1 * 0.30)
                            + (p2 * 0.30)
                            + (lab * 0.20)
                            + (pro * 0.20);

            resultado.setText(String.format("%.2f", promedio));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Ingrese valores numéricos válidos.");
        }
    }
}
