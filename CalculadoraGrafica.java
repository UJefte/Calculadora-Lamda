import java.awt.*;
import javax.swing.*;

public class CalculadoraGrafica extends JFrame {

    JTextField n1, n2;
    JButton btnSum, btnRes, btnDiv, btnMul;
    JLabel txtRes;

    public CalculadoraGrafica() {
        setTitle("Calculadora");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // ====== FUENTE ======
        Font fuente = new Font("Arial", Font.BOLD, 30);

        // ====== CAMPOS ======
        n1 = new JTextField();
        n2 = new JTextField();

        n1.setFont(fuente);
        n2.setFont(fuente);

        n1.setHorizontalAlignment(JTextField.CENTER);
        n2.setHorizontalAlignment(JTextField.CENTER);

        // Panel superior (inputs)
        JPanel pInputs = new JPanel(new GridLayout(2, 1, 5, 5));
        pInputs.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        pInputs.add(n1);
        pInputs.add(n2);

        // ====== BOTONES ======
        JPanel pBotones = new JPanel(new GridLayout(2, 2, 10, 10));
        pBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnSum = crearBoton("+", new Color(76, 175, 80));
        btnRes = crearBoton("-", new Color(244, 67, 54));
        btnMul = crearBoton("*", new Color(33, 150, 243));
        btnDiv = crearBoton("/", new Color(255, 152, 0));

        pBotones.add(btnSum);
        pBotones.add(btnRes);
        pBotones.add(btnMul);
        pBotones.add(btnDiv);

        // ====== RESULTADO ======
        txtRes = new JLabel("0", SwingConstants.CENTER);
        txtRes.setFont(new Font("Arial", Font.BOLD, 40));
        txtRes.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ====== ACCIONES (LAMBDA) ======
        btnSum.addActionListener(e -> operar("+"));
        btnRes.addActionListener(e -> operar("-"));
        btnMul.addActionListener(e -> operar("*"));
        btnDiv.addActionListener(e -> operar("/"));

        // ====== AGREGAR ======
        add(pInputs, BorderLayout.NORTH);
        add(pBotones, BorderLayout.CENTER);
        add(txtRes, BorderLayout.SOUTH);
    }

    // Método para crear botones con estilo
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 30));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }

    public void operar(String op) {
        try {
            double num1 = Double.parseDouble(n1.getText());
            double num2 = Double.parseDouble(n2.getText());
            double resultado = 0;

            switch (op) {
                case "+": resultado = num1 + num2; break;
                case "-": resultado = num1 - num2; break;
                case "*": resultado = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        txtRes.setText("Error");
                        return;
                    }
                    resultado = num1 / num2;
                    break;
            }

            txtRes.setText(String.valueOf(resultado));

        } catch (Exception e) {
            txtRes.setText("Error");
        }
    }

    public static void main(String[] args) {
        new CalculadoraGrafica().setVisible(true);
    }
}