import javax.swing.*;
import java.awt.*;

/**
 * Central login page. It checks the email domain to find the role, then opens that role's
 * dashboard. The password check and the real dashboards are placeholders for your team to build.
 */
public class CentralLoginPage extends JFrame {

    private final JTextField emailField = new JTextField(25);
    private final JPasswordField passwordField = new JPasswordField(25);

    public CentralLoginPage() {
        super("CEVMS Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        form.add(new JLabel("Email:"));
        form.add(emailField);
        form.add(new JLabel("Password:"));
        form.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> handleLogin());
        form.add(new JLabel());
        form.add(loginButton);

        add(form);
        pack();
        setLocationRelativeTo(null);
    }

    private void handleLogin() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        // 1. Detect the role from the email domain
        var roleOpt = EmailRoleResolver.resolve(email);
        if (roleOpt.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "This email is not recognised. Use an official staff email or a public email provider.",
                    "Login failed", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Role role = roleOpt.get();

        // 2. TODO: look up the user in the file, then check the password with checkPassword(password).
        //    Email domain alone does NOT prove identity, so this check must stay.
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your password.",
                    "Login failed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Open the dashboard for this role
        openDashboard(role);
    }

    private void openDashboard(Role role) {
        // TODO: replace with the real dashboard window for each role
        JOptionPane.showMessageDialog(this,
                "Logged in as: " + role.getDisplayName() + "\n(dashboard placeholder)",
                "Welcome", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CentralLoginPage().setVisible(true));
    }
}
