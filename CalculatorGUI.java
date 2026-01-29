import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorGUI extends JFrame implements ActionListener {
    private final JTextField display = new JTextField("0");
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public CalculatorGUI() {
        setTitle("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(display, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] labels = {
                "C", "←", "", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "±", "="
        };

        for (String label : labels) {
            if (label.equals("")) {
                buttons.add(new JLabel());
                continue;
            }
            JButton btn = new JButton(label);
            btn.setFont(new Font("SansSerif", Font.PLAIN, 18));
            btn.addActionListener(this);
            buttons.add(btn);
        }

        add(buttons, BorderLayout.CENTER);
    }

    private void appendDigit(String digit) {
        if (startNewNumber) {
            if (digit.equals(".")) {
                display.setText("0.");
            } else {
                display.setText(digit);
            }
            startNewNumber = false;
        } else {
            if (digit.equals(".") && display.getText().contains(".")) return;
            display.setText(display.getText() + digit);
        }
    }

    private void performOperator(String op) {
        try {
            double displayed = Double.parseDouble(display.getText());
            if (!operator.isEmpty() && !startNewNumber) {
                // compute pending operation first
                double result = compute(firstNumber, operator, displayed);
                display.setText(formatResult(result));
                firstNumber = result;
            } else {
                firstNumber = displayed;
            }
            operator = op;
            startNewNumber = true;
        } catch (NumberFormatException nfe) {
            showError("Invalid number");
        } catch (ArithmeticException ae) {
            showError(ae.getMessage());
        }
    }

    private void computeEquals() {
        if (operator.isEmpty()) return;
        try {
            double second = Double.parseDouble(display.getText());
            double result = compute(firstNumber, operator, second);
            display.setText(formatResult(result));
            operator = "";
            startNewNumber = true;
        } catch (NumberFormatException nfe) {
            showError("Invalid number");
        } catch (ArithmeticException ae) {
            showError(ae.getMessage());
        }
    }

    private double compute(double a, String op, double b) {
        switch (op) {
            case "+":
                return Calculator.add(a, b);
            case "-":
                return Calculator.subtract(a, b);
            case "*":
                return Calculator.multiply(a, b);
            case "/":
                return Calculator.divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }

    private String formatResult(double r) {
        if (r == (long) r) return String.format("%d", (long) r);
        else return String.format("%s", r);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
        display.setText("0");
        operator = "";
        startNewNumber = true;
    }

    private void backspace() {
        if (startNewNumber) return;
        String s = display.getText();
        if (s.length() <= 1) {
            display.setText("0");
            startNewNumber = true;
        } else {
            display.setText(s.substring(0, s.length() - 1));
        }
    }

    private void toggleSign() {
        try {
            double v = Double.parseDouble(display.getText());
            v = -v;
            display.setText(formatResult(v));
        } catch (NumberFormatException nfe) {
            showError("Invalid number");
        }
    }

    private void clearAll() {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = ((JButton) e.getSource()).getText();
        switch (cmd) {
            case "C":
                clearAll();
                break;
            case "←":
                backspace();
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                performOperator(cmd);
                break;
            case "=":
                computeEquals();
                break;
            case ".":
                appendDigit(".");
                break;
            case "±":
                toggleSign();
                break;
            default:
                // digits
                if (cmd.matches("\\d")) {
                    appendDigit(cmd);
                }
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorGUI calc = new CalculatorGUI();
            calc.setVisible(true);
        });
    }
}
