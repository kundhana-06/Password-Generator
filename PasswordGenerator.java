import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator extends JFrame {

    private static final String LOWERCASE_CHARACTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMERIC_CHARACTERS = "0123456789";
    private static final String SPECIAL_CHARACTERS = "!@#$%^&*()-_=+<>?";

    private JSpinner lengthSpinner;
    private JCheckBox includeLowercase;
    private JCheckBox includeUppercase;
    private JCheckBox includeNumbers;
    private JCheckBox includeSymbols;
    private JTextField passwordField;

    public PasswordGenerator() {
        setTitle("Secure Password Generator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null); // Center the window
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("Password Generator");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        add(titleLabel, gbc);

        // Password Length
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(new JLabel("Password Length:"), gbc);

        lengthSpinner = new JSpinner(new SpinnerNumberModel(12, 8, 128, 1));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_END;
        add(lengthSpinner, gbc);

        // Character Type Checkboxes
        includeLowercase = new JCheckBox("Include Lowercase (a-z)", true);
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(includeLowercase, gbc);

        includeUppercase = new JCheckBox("Include Uppercase (A-Z)", true);
        gbc.gridy = 3;
        add(includeUppercase, gbc);

        includeNumbers = new JCheckBox("Include Numbers (0-9)", true);
        gbc.gridy = 4;
        add(includeNumbers, gbc);

        includeSymbols = new JCheckBox("Include Symbols (!@#$...)", true);
        gbc.gridy = 5;
        add(includeSymbols, gbc);

        // Generate Button
        JButton generateButton = new JButton("Generate Password");
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(generateButton, gbc);

        // Result Field
        passwordField = new JTextField();
        passwordField.setEditable(false);
        passwordField.setFont(new Font("Monospaced", Font.BOLD, 16));
        passwordField.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 7;
        gbc.ipady = 10; // Make the text field taller
        add(passwordField, gbc);
        
        // Add ActionListener to the button
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generatePassword();
            }
        });
    }
    
    private void generatePassword() {
        try {
            int length = (int) lengthSpinner.getValue();
            StringBuilder characterPool = new StringBuilder();
            List<Character> passwordChars = new ArrayList<>();
            SecureRandom random = new SecureRandom();

            if (includeLowercase.isSelected()) {
                characterPool.append(LOWERCASE_CHARACTERS);
                passwordChars.add(LOWERCASE_CHARACTERS.charAt(random.nextInt(LOWERCASE_CHARACTERS.length())));
            }
            if (includeUppercase.isSelected()) {
                characterPool.append(UPPERCASE_CHARACTERS);
                 passwordChars.add(UPPERCASE_CHARACTERS.charAt(random.nextInt(UPPERCASE_CHARACTERS.length())));
            }
            if (includeNumbers.isSelected()) {
                characterPool.append(NUMERIC_CHARACTERS);
                passwordChars.add(NUMERIC_CHARACTERS.charAt(random.nextInt(NUMERIC_CHARACTERS.length())));
            }
            if (includeSymbols.isSelected()) {
                characterPool.append(SPECIAL_CHARACTERS);
                passwordChars.add(SPECIAL_CHARACTERS.charAt(random.nextInt(SPECIAL_CHARACTERS.length())));
            }

            if (characterPool.length() == 0) {
                JOptionPane.showMessageDialog(this, "Please select at least one character type.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            for (int i = passwordChars.size(); i < length; i++) {
                passwordChars.add(characterPool.charAt(random.nextInt(characterPool.length())));
            }

            Collections.shuffle(passwordChars);
            
            StringBuilder password = new StringBuilder();
            for (char c : passwordChars) {
                password.append(c);
            }

            passwordField.setText(password.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred during password generation.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        // Run the GUI code on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PasswordGenerator().setVisible(true);
            }
        });
    }
}
