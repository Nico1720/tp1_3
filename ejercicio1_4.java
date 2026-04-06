import javax.swing.*;

public class ejercicio1_4 extends JFrame {

    public ejercicio1_4() {
        setTitle("Ejercicio 1.4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField inputField = new JTextField(10);
        JButton submitButton = new JButton("comprobar");
        JLabel resultLabel = new JLabel("resultado: ");

        submitButton.addActionListener(e -> {
            try {
                short valor = Short.parseShort(inputField.getText());
                short siguiente  =(short) (valor + 1);
                short anterior = (short) (valor - 1);
                resultLabel.setText("<html>Valor: " + valor +
                                    "<br>Siguiente: " + siguiente +
                                    "<br>Anterior: " + anterior + "</html>");
            } catch (NumberFormatException ex) {
                resultLabel.setText("Entrada inválida. Introduce un numero entre -32768 y 32767.");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("introduce un valor short : "));
        panel.add(inputField);
        panel.add(submitButton);
        panel.add(resultLabel);

        add(panel);
        setSize(600, 100);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ejercicio1_4 ejercicio = new ejercicio1_4();
            ejercicio.setVisible(true);
        });
    }
}