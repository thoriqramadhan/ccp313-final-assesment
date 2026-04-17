import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SecureLoginApp extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton applyButton, resetButton, quitButton;
    private JTextField outputUsername, outputPassword;

    public SecureLoginApp() {
        setTitle("Secure Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        mainPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        usernameField = new JTextField(20);
        mainPanel.add(usernameField, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        mainPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        passwordField = new JPasswordField(20);
        mainPanel.add(passwordField, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        applyButton = new JButton("Apply");
        resetButton = new JButton("Reset");
        quitButton = new JButton("Quit");
        buttonPanel.add(applyButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(quitButton);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.weightx = 0;
        mainPanel.add(buttonPanel, gbc);

        // Output Username
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        mainPanel.add(new JLabel("Output Username:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        outputUsername = new JTextField(20);
        outputUsername.setEditable(false);
        outputUsername.setBackground(new Color(230, 230, 230));
        mainPanel.add(outputUsername, gbc);

        // Output Password
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        mainPanel.add(new JLabel("Output Password:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        outputPassword = new JTextField(20);
        outputPassword.setEditable(false);
        outputPassword.setBackground(new Color(230, 230, 230));
        mainPanel.add(outputPassword, gbc);

        // Register listeners
        applyButton.addActionListener(this);
        resetButton.addActionListener(this);
        quitButton.addActionListener(this);

        add(mainPanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == applyButton) {
            outputUsername.setText(usernameField.getText());
            outputPassword.setText(new String(passwordField.getPassword()));
        } else if (source == resetButton) {
            usernameField.setText("");
            passwordField.setText("");
            outputUsername.setText("");
            outputPassword.setText("");
            usernameField.requestFocus();
        } else if (source == quitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SecureLoginApp());
    }
}
