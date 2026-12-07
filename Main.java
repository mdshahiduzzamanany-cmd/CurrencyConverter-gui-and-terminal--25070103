import javax.swing.*;
import java.awt.*;

public class Main {
    private static final AuthService auth = new AuthService();
    private static final CurrencyConverter converter = new CurrencyConverter();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::showHome);
    }

    private static void showHome() {
        JFrame frame = new JFrame("Currency Converter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360, 300);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 35, 20, 35));
        JLabel title = new JLabel("CURRENCY CONVERTER", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title);
        panel.add(makeButton("Login", () -> login(frame)));
        panel.add(makeButton("Register", () -> register(frame)));
        panel.add(makeButton("Forgot Password", () -> forgotPassword(frame)));
        panel.add(makeButton("Guest Login", () -> showConverter("Guest")));
        panel.add(makeButton("Exit", () -> System.exit(0)));

        frame.add(panel);
        frame.setVisible(true);
    }

    private static JButton makeButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        return button;
    }

    private static void login(JFrame parent) {
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        Object[] fields = {"Username:", username, "Password:", password};
        if (JOptionPane.showConfirmDialog(parent, fields, "Login",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        User user = auth.loginUser(username.getText().trim(), new String(password.getPassword()));
        if (user != null) showConverter(user.getUsername());
        else JOptionPane.showMessageDialog(parent, "Invalid username or password!");
    }

    private static void register(JFrame parent) {
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        Object[] fields = {"Username:", username, "Password:", password};
        if (JOptionPane.showConfirmDialog(parent, fields, "Register",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        if (auth.registerUser(username.getText().trim(), new String(password.getPassword())))
            JOptionPane.showMessageDialog(parent, "Registration successful!");
        else JOptionPane.showMessageDialog(parent, "Username exists or fields are empty!");
    }

    private static void forgotPassword(JFrame parent) {
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        Object[] fields = {"Username:", username, "New password:", password};
        if (JOptionPane.showConfirmDialog(parent, fields, "Reset Password",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        if (auth.resetPassword(username.getText().trim(), new String(password.getPassword())))
            JOptionPane.showMessageDialog(parent, "Password updated!");
        else JOptionPane.showMessageDialog(parent, "Username not found or password is empty!");
    }

    private static void showConverter(String username) {
        JFrame frame = new JFrame("Currency Converter - " + username);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(420, 300);
        frame.setLocationRelativeTo(null);

        String[] currencies = {"USD", "BDT", "EUR", "GBP", "INR", "JPY"};
        JTextField amount = new JTextField("1.00");
        JComboBox<String> from = new JComboBox<>(currencies);
        JComboBox<String> to = new JComboBox<>(currencies);
        to.setSelectedItem("BDT");
        JLabel result = new JLabel("Enter amount and click Convert", SwingConstants.CENTER);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(new JLabel("Welcome, " + username));
        panel.add(new JLabel(""));
        panel.add(new JLabel("Amount:")); panel.add(amount);
        panel.add(new JLabel("From:")); panel.add(from);
        panel.add(new JLabel("To:")); panel.add(to);
        panel.add(makeButton("Convert", () -> {
            try {
                double value = Double.parseDouble(amount.getText().trim());
                if (value <= 0) throw new NumberFormatException();
                String source = (String) from.getSelectedItem();
                String target = (String) to.getSelectedItem();
                double converted = converter.convert(value, source, target);
                result.setText(String.format("%.2f %s = %.2f %s", value, source, converted, target));
            } catch (NumberFormatException ex) {
                result.setText("Please enter a valid positive amount.");
            }
        }));
        panel.add(makeButton("Available Currencies", () -> JOptionPane.showMessageDialog(frame,
                "USD - US Dollar\nBDT - Bangladeshi Taka\nEUR - Euro\nGBP - British Pound\nINR - Indian Rupee\nJPY - Japanese Yen")));
        panel.add(result);
        panel.add(makeButton("Logout / Close", frame::dispose));

        frame.add(panel);
        frame.setVisible(true);
    }
}
