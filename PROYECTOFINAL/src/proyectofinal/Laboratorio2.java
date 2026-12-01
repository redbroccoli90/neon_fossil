
package proyectofinal;

import java.awt.*;
import javax.swing.*;

public class Laboratorio2 extends JFrame {

    private JTextField nota;
    private JTextField resultado;

    public Laboratorio2() {

        setTitle("Laboratorio 2 - Calificaciones");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        setContentPane(panel);

        JLabel titulo = new JLabel("CLASIFICACIÓN DE NOTAS");
        titulo.setFont(new Font("Arial", Font.BOLD, 19));
        titulo.setBounds(65, 20, 350, 30);
        panel.add(titulo);

        JLabel lblNota = new JLabel("Ingrese la nota:");
        lblNota.setBounds(40, 80, 130, 25);
        panel.add(lblNota);

        nota = new JTextField();
        nota.setBounds(180, 80, 190, 25);
        panel.add(nota);

        JLabel lblResultado = new JLabel("Calificación:");
        lblResultado.setBounds(40, 130, 130, 25);
        panel.add(lblResultado);

        resultado = new JTextField();
        resultado.setEditable(false);
        resultado.setBounds(180, 130, 190, 25);
        panel.add(resultado);

        JButton evaluar = new JButton("Evaluar");
        evaluar.setBounds(40, 200, 110, 30);
        panel.add(evaluar);

        JButton limpiar = new JButton("Limpiar");
        limpiar.setBounds(160, 200, 110, 30);
        panel.add(limpiar);

        JButton regresar = new JButton("Regresar");
        regresar.setBounds(280, 200, 110, 30);
        panel.add(regresar);

        evaluar.addActionListener(e -> evaluarNota());

        limpiar.addActionListener(e -> {
            nota.setText("");
            resultado.setText("");
        });

        regresar.addActionListener(e -> dispose());
    }

    private void evaluarNota() {

        try {
            double valor = Double.parseDouble(nota.getText());
            String calificacion;

            if (valor < 0 || valor > 100) {
                JOptionPane.showMessageDialog(
                    this, "Ingrese una nota entre 0 y 100.");
                return;
            }

            if (valor >= 91) {
                calificacion = "A - Excelente";
            } else if (valor >= 81) {
                calificacion = "B - Bueno";
            } else if (valor >= 71) {
                calificacion = "C - Regular";
            } else if (valor >= 61) {
                calificacion = "D - Deficiente";
            } else {
                calificacion = "F - Reprobado";
            }

            resultado.setText(calificacion);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Ingrese una nota válida.");
        }
    }
}
