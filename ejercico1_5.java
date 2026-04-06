import javax.swing.*;

public class ejercico1_5 extends JFrame {

    public ejercico1_5() {
        setTitle("Cálculo de la media");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nota1Field = new JTextField(5);
        JTextField nota2Field = new JTextField(5);
        JButton calcularButton = new JButton("Calcular media");
        JLabel resultLabel = new JLabel("La media es: ");

        calcularButton.addActionListener(e -> {
            try {
                int nota1 = Integer.parseInt(nota1Field.getText());
                int nota2 = Integer.parseInt(nota2Field.getText());

                double media = (nota1 + nota2) / 2.0; // 2.0 para obtener decimal

                resultLabel.setText("La media es: " + media);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Entrada inválida. Introduce notas enteras.");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Nota 1: "));
        panel.add(nota1Field);
        panel.add(new JLabel("Nota 2: "));
        panel.add(nota2Field);
        panel.add(calcularButton);
        panel.add(resultLabel);

        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ejercico1_5 ejercicio = new ejercico1_5();
            ejercicio.setVisible(true);
        });
    }
}