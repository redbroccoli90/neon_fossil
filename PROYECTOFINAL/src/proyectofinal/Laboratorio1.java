
package proyectofinal;

import java.awt.*;
import javax.swing.*;
w
public class Laboratorio1 extends JFrame {

    private JTextField nota1;
    private JTextField nota2;
    private JTextField nota3;
    private JTextField resultado;

    public Laboratorio1() {

        setTitle("Laboratorio 1 - Promedio de notas");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        setContentPane(panel);

        JLabel titulo = new JLabel("PROMEDIO DE NOTAS");
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBounds(100, 20, 300, 30);
        panel.add(titulo);

        JLabel lblNota1 = new JLabel("Primera nota:");
        lblNota1.setBounds(40, 70, 130, 25);
        panel.add(lblNota1);

        nota1 = new JTextField();
        nota1.setBounds(190, 70, 180, 25);
        panel.add(nota1);

        JLabel lblNota2 = new JLabel("Segunda nota:");
        lblNota2.setBounds(40, 110, 130, 25);
        panel.add(lblNota2);

        nota2 = new JTextField();
        nota2.setBounds(190, 110, 180, 25);
        panel.add(nota2);

        JLabel lblNota3 = new JLabel("Tercera nota:");
        lblNota3.setBounds(40, 150, 130, 25);
        panel.add(lblNota3);

        nota3 = new JTextField();
        nota3.setBounds(190, 150, 180, 25);
        panel.add(nota3);

        JLabel lblResultado = new JLabel("Promedio:");
        lblResultado.setBounds(40, 190, 130, 25);
        panel.add(lblResultado);

        resultado = new JTextField();
        resultado.setEditable(false);
        resultado.setBounds(190, 190, 180, 25);
        panel.add(resultado);

        JButton calcular = new JButton("Calcular");
        calcular.setBounds(40, 250, 110, 30);
        panel.add(calcular);

        JButton limpiar = new JButton("Limpiar");
        limpiar.setBounds(160, 250, 110, 30);
        panel.add(limpiar);

        JButton regresar = new JButton("Regresar");
        regresar.setBounds(280, 250, 110, 30);
        panel.add(regresar);

        calcular.addActionListener(e -> calcularPromedio());

        limpiar.addActionListener(e -> {
            nota1.setText("");
            nota2.setText("");
            nota3.setText("");
            resultado.setText("");
        });

        regresar.addActionListener(e -> dispose());
    }

    private void calcularPromedio() {

        try {
            double n1 = Double.parseDouble(nota1.getText());
            double n2 = Double.parseDouble(nota2.getText());
            double n3 = Double.parseDouble(nota3.getText());

            if (n1 < 0 || n1 > 100 ||
                n2 < 0 || n2 > 100 ||
                n3 < 0 || n3 > 100) {

                JOptionPane.showMessageDialog(
                    this, "Las notas deben estar entre 0 y 100.");
                return;
            }

            double promedio = (n1 + n2 + n3) / 3;

            resultado.setText(String.format("%.2f", promedio));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Ingrese valores numéricos válidos.");
        }
    }
}
