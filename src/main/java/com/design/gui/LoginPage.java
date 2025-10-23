package com.design.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.design.user.User;

/**
 * Represents a login page GUI for user authentication.
 * This class handles the login and registration interface using Swing components.
 * It also manages user account data loaded from a text file.
 */
public class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, registerButton;
    private static final String FILE_PATH = "user_accounts.txt";
    private Map<String, String> accounts;

    /**
     * Constructs the login page GUI window.
     *
     * @param u An instance of the {@code User} class, representing the user context for login.
     */
    public LoginPage(User u) {
        setTitle("Login Page");
        setSize(300, 200);
        setLocationRelativeTo(null);  // Center the window on the screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        usernameField = new JTextField();
        passwordField = new JPasswordField();
        loginButton = new JButton("Login");
        registerButton = new JButton("Register");

        add(new JLabel("Username:"));
        add(usernameField);
        add(new JLabel("Password:"));
        add(passwordField);
        add(loginButton);
        add(registerButton);

        loadAccounts();

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin(u);
            }
        });

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRegister();
            }
        });

        setVisible(true);
    }

    /**
     * Loads user accounts from the file specified by {@code FILE_PATH}.
     * Each line in the file should be in the format: {@code username:password}.
     * If the file does not exist, a message is printed and a new empty account map is created.
     */
    // ChatGPT wrote this load accounts. It saved me time because I made the accounts file format have username:password
    // Therefore it could just be mapped to the file and loaded in and out.
    private void loadAccounts() {
        accounts = new HashMap<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
            for (String line : lines) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    accounts.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("No existing accounts file found, creating a new one.");
        }
    }

    /**
     * Handles the login process when the user attempts to log in.
     * Validates the entered credentials against the loaded accounts map.
     *
     * @param u The {@link User} object that will be updated upon successful login.
     */
    private void handleLogin(User u) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        usernameField.setText("");
        passwordField.setText("");

        if (accounts.containsKey(username) && accounts.get(username).equals(password)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            u.setUsername(username);
            u.setPassword(password);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.");
        }
    }

    /**
     * Handles the registration process for new users.
     * Checks if the username already exists, and if not, writes the new credentials
     * to the account file and updates the accounts map.
     */
    // Chat gpt code for handling the registration hashmap
    private void handleRegister() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        usernameField.setText("");
        passwordField.setText("");

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and password cannot be empty.");
            return;
        }

        if (accounts.containsKey(username)) {
            JOptionPane.showMessageDialog(this, "Username already exists.");
        } else {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
                writer.write(username + ":" + password);
                writer.newLine();
                accounts.put(username, password);
                JOptionPane.showMessageDialog(this, "Registration successful!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving account.");
            }
        }
    }

}
