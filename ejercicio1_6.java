
import javax.swing.*;

public class ejercicio1_6 extends JFrame {

    public ejercicio1_6() {
        setTitle("Media entera de tres notas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nota1Field = new JTextField(5);
        JTextField nota2Field = new JTextField(5);
        JTextField nota3Field = new JTextField(5);
        JButton calcularButton = new JButton("Calcular media");
        JLabel resultLabel = new JLabel("La media entera es: ");

        calcularButton.addActionListener(e -> {
            try {
                double nota1 = Double.parseDouble(nota1Field.getText());
                double nota2 = Double.parseDouble(nota2Field.getText());
                double nota3 = Double.parseDouble(nota3Field.getText());

                double media = (nota1 + nota2 + nota3) / 3.0;

                int mediaEntera = (int) media; // solo la parte entera

                resultLabel.setText("La media entera es: " + mediaEntera);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Entrada inválida. Introduce números válidos.");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Nota 1: "));
        panel.add(nota1Field);
        panel.add(new JLabel("Nota 2: "));
        panel.add(nota2Field);
        panel.add(new JLabel("Nota 3: "));
        panel.add(nota3Field);
        panel.add(calcularButton);
        panel.add(resultLabel);

        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ejercicio1_6 ejercicio = new ejercicio1_6();
            ejercicio.setVisible(true);
        });
    }
}