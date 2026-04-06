import javax.swing.*;

public class ejercicio1_3 extends JFrame {

    public ejercicio1_3() {
        setTitle("Ejercicio 1.3");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField inputField = new JTextField(10);
        JTextField cumpleañosField = new JTextField(10);
        JButton submitButton = new JButton("calcular");
        JLabel resultLabel = new JLabel("tu edad es: ");

        submitButton.addActionListener(e -> {
            try {
                int input = Integer.parseInt(inputField.getText());
                int cumpleaños =Integer.parseInt(cumpleañosField.getText());

                int edad = input - cumpleaños;
                
                resultLabel.setText("tu edad es: " + edad);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Entrada inválida. Introduce un año valido.");
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("año actual: "));
        panel.add(inputField);
        panel.add(new JLabel("año de nacimiento: "));
        panel.add(cumpleañosField);
        panel.add(submitButton);
        panel.add(resultLabel);

        add(panel);
        setSize(600, 100);
        setLocationRelativeTo(null);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ejercicio1_3 ejercicio = new ejercicio1_3();
            ejercicio.setVisible(true);
        });
    }
}