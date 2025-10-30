import javax.swing.*;
import java.awt.*;

public class Calculator extends JFrame {
    private final JTextField display = new JTextField();
    private double result = 0;
    private String lastOperator = "=";
    private boolean startNewNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(320, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        display.setFont(new Font("Arial", Font.PLAIN, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setText("0");
        add(display, BorderLayout.NORTH);

        String[] buttons = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+",
            "C","⌫"
        };

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(_ -> onButtonPress(text));
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    private void onButtonPress(String text) {
        if ("0123456789.".contains(text)) {
            if (startNewNumber) {
                display.setText(text.equals(".") ? "0." : text);
                startNewNumber = false;
            } else {
                if (text.equals(".") && display.getText().contains(".")) return;
                display.setText(display.getText() + text);
            }
            return;
        }

        if (text.equals("C")) {
            display.setText("0");
            result = 0;
            lastOperator = "=";
            startNewNumber = true;
            return;
        }

        if (text.equals("⌫")) {
            String s = display.getText();
            if (s.length() <= 1) {
                display.setText("0");
                startNewNumber = true;
            } else {
                display.setText(s.substring(0, s.length() - 1));
            }
            return;
        }

        double x = Double.parseDouble(display.getText());
        calculate(x);
        lastOperator = text;
        startNewNumber = true;
        display.setText(Double.toString(result).replaceAll("\\.0+$", ""));
    }

    private void calculate(double x) {
        switch (lastOperator) {
            case "=" -> result = x;
            case "+" -> result += x;
            case "-" -> result -= x;
            case "*" -> result *= x;
            case "/" -> {
                if (x == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                result /= x;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}

