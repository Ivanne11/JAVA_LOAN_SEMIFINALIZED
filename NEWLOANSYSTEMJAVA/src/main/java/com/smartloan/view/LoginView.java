package com.smartloan.view;

import com.formdev.flatlaf.FlatDarkLaf;
import com.smartloan.controller.LoginController;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * LoginView - Login screen with modern FlatLaf theme
 */
public class LoginView extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final Color CHARCOAL = new Color(8, 12, 22);
    private static final Color MIDNIGHT = new Color(15, 23, 42);
    private static final Color GLASS = new Color(255, 255, 255, 34);
    private static final Color GLASS_BORDER = new Color(255, 255, 255, 88);
    private static final Color TEXT = new Color(241, 245, 249);
    private static final Color MUTED = new Color(203, 213, 225);
    private static final Color ACCENT = new Color(56, 189, 248);
    private static final Color ACCENT_HOVER = new Color(34, 211, 238);
    private static final Color VALID = new Color(74, 222, 128);
    private static final Color INVALID = new Color(248, 113, 113);
    private static final Color FIELD_BG = new Color(15, 23, 42);

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel usernameErrorLabel;
    private JLabel passwordErrorLabel;
    private JLabel usernameWarningLabel;
    private JLabel passwordWarningLabel;
    private JPanel usernameInputPanel;
    private JPanel passwordInputPanel;
    private JButton loginButton;
    private JButton passwordVisibilityButton;
    private char defaultPasswordEchoChar;
    private boolean passwordVisible;
    private boolean usernameValid;
    private boolean passwordValid;
    private boolean usernameTouched;
    private boolean passwordTouched;
    private transient LoginController controller;

    @SuppressWarnings("this-escape")
    public LoginView() {
        initializeUI();
    }

    @SuppressWarnings("this-escape")
    public LoginView(LoginController controller) {
        setController(controller);
        initializeUI();
    }

    private void initializeUI() {
        // Set FlatLaf theme
        FlatDarkLaf.setup();
        UIManager.put("Button.arc", 16);
        UIManager.put("Component.arc", 16);

        setTitle("Smart Loan - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(640, 620);
        setMinimumSize(new Dimension(540, 560));
        setLocationRelativeTo(null);
        setResizable(true);

        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(0, 0, CHARCOAL,
                                                          getWidth(), getHeight(), new Color(17, 24, 55));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                g2d.setColor(new Color(56, 189, 248, 28));
                g2d.fillOval(-120, -90, 340, 260);
                g2d.setColor(new Color(16, 185, 129, 24));
                g2d.fillOval(getWidth() - 210, getHeight() - 190, 340, 260);
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(36, 36, 36, 36));

        JPanel glassCard = new GlassPanel();
        glassCard.setLayout(new BorderLayout(10, 22));
        glassCard.setBorder(BorderFactory.createEmptyBorder(32, 40, 40, 40));
        glassCard.setPreferredSize(new Dimension(440, 500));

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        JLabel titleLabel = new JLabel("Smart Loan");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 34));
        titleLabel.setForeground(TEXT);
        JLabel subtitleLabel = new JLabel("Loan Management System");
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(MUTED);
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(6));
        titlePanel.add(subtitleLabel);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 10, 7, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        // Username field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(TEXT);
        usernameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(usernameLabel, gbc);

        gbc.gridy = 1;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleTextField(usernameField);
        usernameWarningLabel = createWarningLabel();
        usernameInputPanel = createFieldPanel(usernameField, usernameWarningLabel);
        formPanel.add(usernameInputPanel, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 10, 8, 10);
        usernameErrorLabel = createErrorLabel();
        formPanel.add(usernameErrorLabel, gbc);

        // Password field
        gbc.gridy = 3;
        gbc.insets = new Insets(7, 10, 7, 10);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(TEXT);
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(passwordLabel, gbc);

        gbc.gridy = 4;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleTextField(passwordField);
        defaultPasswordEchoChar = passwordField.getEchoChar();
        passwordWarningLabel = createWarningLabel();
        passwordInputPanel = createPasswordPanel();
        formPanel.add(passwordInputPanel, gbc);

        gbc.gridy = 5;
        gbc.insets = new Insets(0, 10, 8, 10);
        passwordErrorLabel = createErrorLabel();
        formPanel.add(passwordErrorLabel, gbc);

        // Login button
        gbc.gridy = 6;
        gbc.insets = new Insets(16, 10, 4, 10);
        loginButton = createGlowButton("Login");
        loginButton.setEnabled(false);
        loginButton.addActionListener(e -> handleLogin());
        formPanel.add(loginButton, gbc);
        installRealtimeValidation();

        glassCard.add(titlePanel, BorderLayout.NORTH);
        glassCard.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(glassCard);

        add(mainPanel);
    }

    private void styleTextField(JTextField field) {
        field.setBorder(new GlowBorder(FieldState.NEUTRAL, false));
        field.setBackground(FIELD_BG);
        field.setForeground(TEXT);
        field.setCaretColor(ACCENT);
        field.setSelectionColor(ACCENT_HOVER);
        field.setSelectedTextColor(new Color(2, 6, 23));
        field.setOpaque(true);
        field.putClientProperty("JTextField.placeholderText", null);
    }

    private JPanel createFieldPanel(JTextField field, JLabel warningLabel) {
        JPanel panel = new JPanel(new BorderLayout(8, 0));
        panel.setOpaque(false);
        panel.add(field, BorderLayout.CENTER);
        panel.add(warningLabel, BorderLayout.EAST);
        return panel;
    }

    private JLabel createWarningLabel() {
        JLabel label = new JLabel("!");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(INVALID);
        label.setPreferredSize(new Dimension(22, 42));
        label.setVisible(false);
        return label;
    }

    private JLabel createErrorLabel() {
        JLabel label = new JLabel(" ");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(new Color(254, 202, 202));
        return label;
    }

    private JPanel createPasswordPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 0));
        panel.setOpaque(false);

        passwordVisibilityButton = createGhostButton("Show");
        passwordVisibilityButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        passwordVisibilityButton.addActionListener(e -> togglePasswordVisibility());

        JPanel trailingPanel = new JPanel(new BorderLayout(6, 0));
        trailingPanel.setOpaque(false);
        trailingPanel.add(passwordWarningLabel, BorderLayout.WEST);
        trailingPanel.add(passwordVisibilityButton, BorderLayout.EAST);

        panel.add(passwordField, BorderLayout.CENTER);
        panel.add(trailingPanel, BorderLayout.EAST);
        return panel;
    }

    private void installRealtimeValidation() {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validateLoginFields();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validateLoginFields();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                validateLoginFields();
            }
        };

        usernameField.getDocument().addDocumentListener(listener);
        passwordField.getDocument().addDocumentListener(listener);

        usernameField.addFocusListener(new ValidationFocusListener(usernameField, usernameInputPanel));
        passwordField.addFocusListener(new ValidationFocusListener(passwordField, passwordInputPanel));
        updateLoginButtonState();
    }

    private void validateLoginFields() {
        usernameTouched = usernameTouched || !usernameField.getText().isEmpty();
        passwordTouched = passwordTouched || !new String(passwordField.getPassword()).isEmpty();
        usernameValid = validateField(usernameField, usernameErrorLabel, usernameWarningLabel, "Username", usernameTouched);
        passwordValid = validateField(passwordField, passwordErrorLabel, passwordWarningLabel, "Password", passwordTouched);
        updateLoginButtonState();
    }

    private void updateLoginButtonState() {
        usernameValid = isFieldValid(usernameField.getText());
        passwordValid = isFieldValid(new String(passwordField.getPassword()));
        loginButton.setEnabled(usernameValid && passwordValid);
    }

    private boolean validateField(JTextField field, JLabel errorLabel, JLabel warningLabel, String fieldName, boolean touched) {
        String value = field.getText();
        if (!touched && value.isEmpty()) {
            errorLabel.setText(" ");
            warningLabel.setVisible(false);
            field.setBorder(new GlowBorder(FieldState.NEUTRAL, field.hasFocus()));
            return false;
        }

        String message = getValidationMessage(value, fieldName);
        boolean valid = message.isEmpty();
        errorLabel.setText(valid ? " " : message);
        warningLabel.setVisible(!valid);
        field.setBorder(new GlowBorder(valid ? FieldState.VALID : FieldState.INVALID, field.hasFocus()));
        return valid;
    }

    private boolean isFieldValid(String value) {
        return !value.isEmpty()
                && !value.trim().isEmpty()
                && value.equals(value.trim())
                && value.length() >= 3;
    }

    private String getValidationMessage(String value, String fieldName) {
        if (value.isEmpty()) {
            return fieldName + " is required.";
        }
        if (value.trim().isEmpty()) {
            return "Spaces are not allowed.";
        }
        if (!value.equals(value.trim())) {
            return fieldName + " cannot start or end with spaces.";
        }
        if (value.length() < 3) {
            return fieldName + " must be at least 3 characters.";
        }
        return "";
    }

    private JButton createGlowButton(String text) {
        JButton button = new GlowButton(text, ACCENT, ACCENT_HOVER);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(new Color(2, 6, 23));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 52));
        return button;
    }

    private JButton createGhostButton(String text) {
        JButton button = new GlowButton(text, new Color(30, 41, 59), new Color(51, 65, 85));
        button.setForeground(TEXT);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(76, 46));
        return button;
    }

    private static class GlowButton extends JButton {
        private static final long serialVersionUID = 1L;
        private final Color base;
        private final Color hover;
        private boolean hovered;

        GlowButton(String text, Color base, Color hover) {
            super(text);
            this.base = base;
            this.hover = hover;
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = getModel().isPressed() ? base.darker() : hovered ? hover : base;
            if (hovered) {
                g2d.setColor(new Color(fill.getRed(), fill.getGreen(), fill.getBlue(), 90));
                g2d.fillRoundRect(4, 7, getWidth() - 8, getHeight() - 8, 24, 24);
            }
            g2d.setColor(fill);
            g2d.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
            g2d.dispose();
            super.paintComponent(g);
        }
    }

    private static class GlassPanel extends JPanel {
        private static final long serialVersionUID = 1L;

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int width = getWidth();
            int height = getHeight();

            g2d.setColor(new Color(0, 0, 0, 72));
            g2d.fillRoundRect(8, 10, width - 16, height - 16, 34, 34);
            g2d.setColor(GLASS);
            g2d.fillRoundRect(0, 0, width - 1, height - 10, 30, 30);
            g2d.setColor(GLASS_BORDER);
            g2d.drawRoundRect(0, 0, width - 1, height - 10, 30, 30);
            g2d.dispose();
            super.paintComponent(g);
        }

        @Override
        public boolean isOpaque() {
            return false;
        }
    }

    private static class GlowBorder extends AbstractBorder {
        private static final long serialVersionUID = 1L;
        private final FieldState state;
        private final boolean focused;

        GlowBorder(FieldState state, boolean focused) {
            this.state = state;
            this.focused = focused;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color line = switch (state) {
                case VALID -> VALID;
                case INVALID -> INVALID;
                case NEUTRAL -> focused ? ACCENT : new Color(148, 163, 184, 120);
            };
            if (focused) {
                g2d.setColor(new Color(line.getRed(), line.getGreen(), line.getBlue(), 52));
                g2d.setStroke(new BasicStroke(5f));
                g2d.draw(new RoundRectangle2D.Double(x + 3, y + 3, width - 7, height - 7, 20, 20));
            }
            g2d.setColor(line);
            g2d.setStroke(new BasicStroke(focused ? 2f : 1f));
            g2d.draw(new RoundRectangle2D.Double(x + 2, y + 2, width - 5, height - 5, 18, 18));
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(10, 14, 10, 14);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.set(10, 14, 10, 14);
            return insets;
        }
    }

    private void togglePasswordVisibility() {
        passwordVisible = !passwordVisible;
        passwordField.setEchoChar(passwordVisible ? (char) 0 : defaultPasswordEchoChar);
        passwordVisibilityButton.setText(passwordVisible ? "Hide" : "Show");
        passwordField.requestFocusInWindow();
    }

    private void handleLogin() {
        usernameTouched = true;
        passwordTouched = true;
        validateLoginFields();
        if (!usernameValid || !passwordValid) {
            return;
        }

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                    "Please enter username and password", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (controller == null) {
            showLoginError("Login controller is not available. Restart the application.");
            return;
        }

        controller.handleLogin(username, password);
    }

    public void setController(LoginController controller) {
        this.controller = controller;
        if (controller != null) {
            controller.setLoginView(this);
        }
    }

    public void showLoginError(String message) {
        JOptionPane.showMessageDialog(this, message, "Login Failed", JOptionPane.ERROR_MESSAGE);
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        usernameTouched = false;
        passwordTouched = false;
        usernameErrorLabel.setText(" ");
        passwordErrorLabel.setText(" ");
        usernameWarningLabel.setVisible(false);
        passwordWarningLabel.setVisible(false);
        usernameField.setBorder(new GlowBorder(FieldState.NEUTRAL, usernameField.hasFocus()));
        passwordField.setBorder(new GlowBorder(FieldState.NEUTRAL, passwordField.hasFocus()));
        updateLoginButtonState();
    }

    private class ValidationFocusListener extends FocusAdapter {
        private final JTextField field;
        private final JComponent componentToShake;

        ValidationFocusListener(JTextField field, JComponent componentToShake) {
            this.field = field;
            this.componentToShake = componentToShake;
        }

        @Override
        public void focusGained(FocusEvent e) {
            if (field == usernameField) {
                usernameTouched = usernameTouched || !usernameField.getText().isEmpty();
            } else {
                passwordTouched = passwordTouched || !new String(passwordField.getPassword()).isEmpty();
            }
            validateLoginFields();
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (field == usernameField) {
                usernameTouched = true;
            } else {
                passwordTouched = true;
            }
            validateLoginFields();
            if (field.getText().trim().isEmpty()) {
                shake(componentToShake);
            }
        }
    }

    private void shake(JComponent component) {
        Point start = component.getLocation();
        int[] offsets = {0, -8, 8, -6, 6, -3, 3, 0};
        final int[] index = {0};
        javax.swing.Timer timer = new javax.swing.Timer(28, null);
        timer.addActionListener(e -> {
            component.setLocation(start.x + offsets[index[0]], start.y);
            index[0]++;
            if (index[0] >= offsets.length) {
                component.setLocation(start);
                timer.stop();
            }
        });
        timer.start();
    }

    private enum FieldState {
        NEUTRAL,
        VALID,
        INVALID
    }
}
