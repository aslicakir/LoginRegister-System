import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, registerButton;
    private JTextArea messageArea;

    private String correctUsername = "admin";
    private String correctPassword = "Admin@123";

    public LoginPage() {
        setTitle("Login Page");
        setSize(450, 300);  // genişlik ve yükseklik artırıldı
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        loginButton = new JButton("Login");
        loginButton.addActionListener(this);

        registerButton = new JButton("Register");
        registerButton.addActionListener(e -> openRegisterPage());

        messageArea = new JTextArea();
        messageArea.setForeground(Color.RED);
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setOpaque(false);
        messageArea.setFont(new JLabel().getFont());
        messageArea.setFocusable(false);
        messageArea.setBorder(null);
        messageArea.setPreferredSize(new Dimension(400, 60));  // daha geniş ve yüksek

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel());
        panel.add(loginButton);
        panel.add(new JLabel());
        panel.add(registerButton);
        panel.add(messageArea);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String enteredUsername = usernameField.getText().trim();
        String enteredPassword = new String(passwordField.getPassword());

        if (!enteredUsername.equals(correctUsername)) {
            messageArea.setText("Invalid username.");
            return;
        }

        if (!enteredPassword.equals(correctPassword)) {
            messageArea.setText("Incorrect password.");
            return;
        }

        if (!isPasswordValid(enteredPassword)) {
            messageArea.setText("Password doesn't meet security rules.");
            return;
        }

        openSecondPage();
    }

    public boolean isPasswordValid(String password) {
        if (password.length() < 8) return false;

        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else if ("!@#$%^&*()-_=+[{]}|;:',<.>/?".contains(String.valueOf(ch))) hasSpecial = true;
        }

        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    private void openSecondPage() {
        JFrame secondFrame = new JFrame("Welcome");
        secondFrame.setSize(300, 150);
        secondFrame.setLocationRelativeTo(null);
        secondFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel welcomeLabel = new JLabel("Login Successful!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        secondFrame.add(welcomeLabel);
        secondFrame.setVisible(true);

        this.dispose();
    }

    private void openRegisterPage() {
        new RegisterPage(this);
        this.setVisible(false);
    }

    public void setCorrectCredentials(String username, String password) {
        this.correctUsername = username;
        this.correctPassword = password;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }
}

class RegisterPage extends JFrame implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;
    private JTextArea messageArea;

    private LoginPage loginPage;

    public RegisterPage(LoginPage loginPage) {
        this.loginPage = loginPage;

        setTitle("Register Page");
        setSize(500, 300);  // genişlik ve yükseklik artırıldı
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JLabel usernameLabel = new JLabel("New Username:");
        JLabel passwordLabel = new JLabel("New Password:");

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        registerButton = new JButton("Register");
        registerButton.addActionListener(this);

        messageArea = new JTextArea();
        messageArea.setForeground(Color.RED);
        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setOpaque(false);
        messageArea.setFont(new JLabel().getFont());
        messageArea.setFocusable(false);
        messageArea.setBorder(null);
        messageArea.setPreferredSize(new Dimension(450, 60));  // geniş ve yüksek

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel());
        panel.add(registerButton);
        panel.add(messageArea);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String newUsername = usernameField.getText().trim();
        String newPassword = new String(passwordField.getPassword());

        if (newUsername.isEmpty() || newPassword.isEmpty()) {
            messageArea.setText("Username and password cannot be empty.");
            return;
        }

        if (!loginPage.isPasswordValid(newPassword)) {
            messageArea.setText("Password must be at least 8 chars, include upper, lower, digit and special char.");
            return;
        }

        loginPage.setCorrectCredentials(newUsername, newPassword);

        JOptionPane.showMessageDialog(this, "Registration successful! Please login.");
        this.dispose();
        loginPage.setVisible(true);
    }
}
