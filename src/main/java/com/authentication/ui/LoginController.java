package com.authentication.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.geometry.Bounds;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.geometry.Pos;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.animation.ScaleTransition;
import javafx.util.Duration;
import com.authentication.security.AuthenticationService;
import com.authentication.security.PasswordStrengthChecker;
import com.authentication.security.PasswordStrengthChecker.StrengthLevel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Enhanced Login and Registration Controller for JavaFX UI
 */
public class LoginController {
    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);
    private final AuthenticationService authService = new AuthenticationService();
    private VBox rootView;
    private Label statusLabel;

    public LoginController() {
        initializeUI();
    }

    /**
     * Initializes the user interface with vibrant gradient backgrounds
     */
    private void initializeUI() {
        rootView = new VBox(0);
        
        // Create vibrant gradient background (Purple -> Violet -> Pink)
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true,
            javafx.scene.paint.CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#667eea")),
            new Stop(0.5, Color.web("#764ba2")),
            new Stop(1, Color.web("#f093fb"))
        );
        
        BackgroundFill bgFill = new BackgroundFill(gradient, null, null);
        rootView.setBackground(new Background(bgFill));

        // Header
        VBox header = createHeader();
        
        // Main content area
        TabPane tabPane = createTabPane();
        
        // Status area
        VBox statusArea = createStatusArea();

        rootView.getChildren().addAll(header, tabPane, statusArea);
        VBox.setVgrow(tabPane, javafx.scene.layout.Priority.ALWAYS);
    }

    /**
     * Creates the header section with enhanced styling
     */
    private VBox createHeader() {
        VBox header = new VBox(10);
        header.setPadding(new Insets(30, 20, 20, 20));
        header.setStyle(
            "-fx-background-color: linear-gradient(180deg, rgba(0, 0, 0, 0.2) 0%, rgba(0, 0, 0, 0.05) 100%);"
        );
        header.setAlignment(Pos.CENTER);
        
        // Add drop shadow to header
        DropShadow headerShadow = new DropShadow();
        headerShadow.setRadius(10);
        headerShadow.setOffsetY(3);
        headerShadow.setColor(Color.web("#00000030"));
        header.setEffect(headerShadow);

        Label titleLabel = new Label("🔐 Secure Authentication");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.WHITE);

        Label subtitleLabel = new Label("Professional Security System");
        subtitleLabel.setFont(Font.font("Segoe UI", 14));
        subtitleLabel.setTextFill(Color.web("#e0e0e0"));

        header.getChildren().addAll(titleLabel, subtitleLabel);
        return header;
    }

    /**
     * Creates the tab pane with enhanced styling and vibrant colors
     */
    private TabPane createTabPane() {
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabPane.setPadding(new Insets(0));
        tabPane.setStyle(
            "-fx-tab-min-width: 150px;" +
            "-fx-tab-min-height: 50px;" +
            "-fx-padding: 0;" +
            "-fx-focus-color: transparent;" +
            "-fx-faint-focus-color: transparent;" +
            "-fx-tab-label-padding: 0.833333em;" +
            "-fx-background-color: #ffffff;"
        );

        ScrollPane loginScroll = new ScrollPane(createLoginForm());
        loginScroll.setFitToWidth(true);
        Tab loginTab = new Tab("🔑 Login", loginScroll);
        loginTab.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        loginTab.setClosable(false);

        ScrollPane registerScroll = new ScrollPane(createRegistrationForm());
        registerScroll.setFitToWidth(true);
        Tab registerTab = new Tab("✓ Register", registerScroll);
        registerTab.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        registerTab.setClosable(false);

        tabPane.getTabs().addAll(loginTab, registerTab);
        return tabPane;
    }

    /**
     * Creates the status area
     */
    private VBox createStatusArea() {
        VBox statusArea = new VBox();
        statusArea.setPadding(new Insets(10, 20, 15, 20));
        statusArea.setStyle("-fx-background-color: rgba(0, 0, 0, 0.1);");

        statusLabel = new Label("Ready");
        statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #b0b0b0;");

        statusArea.getChildren().add(statusLabel);
        return statusArea;
    }

    /**
     * Creates the login form with enhanced UI
     */
    private VBox createLoginForm() {
        VBox form = new VBox(15);
        form.setPadding(new Insets(25));
        
        // Create subtle gradient for form
        LinearGradient formGradient = new LinearGradient(
            0, 0, 0, 1, true,
            javafx.scene.paint.CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#f8f9fa")),
            new Stop(1, Color.web("#f0f1f5"))
        );
        
        BackgroundFill bgFill = new BackgroundFill(formGradient, null, null);
        form.setBackground(new Background(bgFill));
        
        form.setStyle(
            "-fx-border-color: #e0e0e0;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 10;"
        );
        
        // Add shadow to form
        DropShadow formShadow = new DropShadow();
        formShadow.setRadius(12);
        formShadow.setOffsetX(0);
        formShadow.setOffsetY(2);
        formShadow.setColor(Color.web("#00000015"));
        form.setEffect(formShadow);

        // Username field
        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        usernameLabel.setTextFill(Color.web("#333333"));

        TextField usernameField = createStyledTextField("Enter username");

        // Password field
        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        passwordLabel.setTextFill(Color.web("#333333"));

        HBox passwordBox = createPasswordField();
        PasswordField passwordField = (PasswordField) passwordBox.getChildren().get(0);

        // Login button
        Button loginButton = createStyledButton("Login", 150);
        loginButton.setStyle(
            "-fx-background-color: linear-gradient(135deg, #667eea 0%, #764ba2 100%);" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 12px 40px;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );

        // Status message
        Label messageLabel = new Label("");
        messageLabel.setStyle("-fx-font-size: 12px; -fx-wrap-text: true;");
        messageLabel.setWrapText(true);

        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                showError(messageLabel, "⚠ Please fill in all fields");
                return;
            }

            try {
                if (authService.authenticateUser(username, password)) {
                    showSuccess(messageLabel, "✓ Login successful!");
                    statusLabel.setText("Current user: " + authService.getCurrentUser() + " | Logged in");
                    statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #4CAF50;");
                    usernameField.clear();
                    passwordField.clear();
                } else {
                    showError(messageLabel, "✗ Invalid username or password");
                }
            } catch (Exception ex) {
                logger.error("Login error", ex);
                showError(messageLabel, "✗ Error during login: " + ex.getMessage());
            }
        });

        form.getChildren().addAll(
            usernameLabel, usernameField,
            passwordLabel, passwordBox,
            createButtonBox(loginButton),
            messageLabel
        );

        return form;
    }

    /**
     * Creates the registration form with enhanced UI
     */
    private VBox createRegistrationForm() {
        VBox form = new VBox(15);
        form.setPadding(new Insets(25));
        
        // Create subtle gradient for form
        LinearGradient formGradient = new LinearGradient(
            0, 0, 0, 1, true,
            javafx.scene.paint.CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#f8f9fa")),
            new Stop(1, Color.web("#f0f1f5"))
        );
        
        BackgroundFill bgFill = new BackgroundFill(formGradient, null, null);
        form.setBackground(new Background(bgFill));
        
        form.setStyle(
            "-fx-border-color: #e0e0e0;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 10;"
        );
        
        // Add shadow to form
        DropShadow formShadow = new DropShadow();
        formShadow.setRadius(12);
        formShadow.setOffsetX(0);
        formShadow.setOffsetY(2);
        formShadow.setColor(Color.web("#00000015"));
        form.setEffect(formShadow);

        // Username field
        Label usernameLabel = new Label("Username");
        usernameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        usernameLabel.setTextFill(Color.web("#333333"));

        TextField usernameField = createStyledTextField("Choose a username");

        // Password field
        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        passwordLabel.setTextFill(Color.web("#333333"));

        HBox passwordBox = createPasswordField();
        PasswordField passwordField = (PasswordField) passwordBox.getChildren().get(0);

        // Confirm password field
        Label confirmLabel = new Label("Confirm Password");
        confirmLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        confirmLabel.setTextFill(Color.web("#333333"));

        HBox confirmBox = createPasswordField();
        PasswordField confirmField = (PasswordField) confirmBox.getChildren().get(0);

        // Password strength indicator with improved design
        Label strengthLabel = new Label("Password Strength:");
        strengthLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        strengthLabel.setTextFill(Color.web("#333333"));

        ProgressBar strengthBar = new ProgressBar(0);
        strengthBar.setPrefWidth(Double.MAX_VALUE);
        strengthBar.setStyle("-fx-accent: #cccccc;");
        strengthBar.setMinHeight(8);

        Label strengthTextLabel = new Label("");
        strengthTextLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        // Requirements text
        TextArea requirementsText = new TextArea();
        requirementsText.setPrefRowCount(5);
        requirementsText.setWrapText(true);
        requirementsText.setEditable(false);
        requirementsText.setStyle(
            "-fx-font-size: 11px;" +
            "-fx-control-inner-background: #ffffff;" +
            "-fx-text-fill: #333333;" +
            "-fx-border-color: #e0e0e0;" +
            "-fx-padding: 8px;"
        );

        // Real-time password strength checking
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null || newVal.isEmpty()) {
                strengthBar.setProgress(0);
                strengthTextLabel.setText("");
                requirementsText.setText("");
                return;
            }

            StrengthLevel level = PasswordStrengthChecker.checkStrength(newVal);
            strengthBar.setProgress((double) level.getScore() / 5);

            // Color based on strength with vibrant colors
            String barStyle = "-fx-accent: #cccccc;";
            switch (level) {
                case VERY_WEAK:
                    barStyle = "-fx-accent: linear-gradient(90deg, #ff4444 0%, #ff6b6b 100%);";
                    strengthTextLabel.setTextFill(Color.web("#ff4444"));
                    break;
                case WEAK:
                    barStyle = "-fx-accent: linear-gradient(90deg, #ff8844 0%, #ffa060 100%);";
                    strengthTextLabel.setTextFill(Color.web("#ff8844"));
                    break;
                case FAIR:
                    barStyle = "-fx-accent: linear-gradient(90deg, #ffbb33 0%, #ffc857 100%);";
                    strengthTextLabel.setTextFill(Color.web("#ffbb33"));
                    break;
                case GOOD:
                    barStyle = "-fx-accent: linear-gradient(90deg, #00aa00 0%, #33dd33 100%);";
                    strengthTextLabel.setTextFill(Color.web("#00aa00"));
                    break;
                case STRONG:
                    barStyle = "-fx-accent: linear-gradient(90deg, #00cc00 0%, #33ff33 100%);";
                    strengthTextLabel.setTextFill(Color.web("#00cc00"));
                    break;
                case VERY_STRONG:
                    barStyle = "-fx-accent: linear-gradient(90deg, #00dd00 0%, #33ff99 100%);";
                    strengthTextLabel.setTextFill(Color.web("#00dd00"));
                    break;
            }

            strengthBar.setStyle(barStyle);
            strengthTextLabel.setText(level.getLabel());
            requirementsText.setText(PasswordStrengthChecker.getRequirementsMessage(newVal));
        });

        // Register button
        Button registerButton = createStyledButton("Register", 150);
        registerButton.setStyle(
            "-fx-background-color: linear-gradient(135deg, #667eea 0%, #764ba2 100%);" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 12px 40px;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );

        // Status message
        Label messageLabel = new Label("");
        messageLabel.setStyle("-fx-font-size: 12px; -fx-wrap-text: true;");
        messageLabel.setWrapText(true);

        registerButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            String confirmPassword = confirmField.getText();

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                showError(messageLabel, "⚠ Please fill in all fields");
                return;
            }

            if (!password.equals(confirmPassword)) {
                showError(messageLabel, "✗ Passwords do not match");
                return;
            }

            StrengthLevel strength = PasswordStrengthChecker.checkStrength(password);
            if (strength.getScore() < StrengthLevel.GOOD.getScore()) {
                showError(messageLabel, "✗ Password is not strong enough. Minimum: GOOD");
                return;
            }

            try {
                if (authService.registerUser(username, password)) {
                    showSuccess(messageLabel, "✓ Registration successful! You can now login.");
                    usernameField.clear();
                    passwordField.clear();
                    confirmField.clear();
                } else {
                    showError(messageLabel, "✗ Username already exists");
                }
            } catch (Exception ex) {
                logger.error("Registration error", ex);
                showError(messageLabel, "✗ Error during registration: " + ex.getMessage());
            }
        });

        form.getChildren().addAll(
            usernameLabel, usernameField,
            passwordLabel, passwordBox,
            confirmLabel, confirmBox,
            strengthLabel,
            strengthBar,
            strengthTextLabel,
            new Label("Requirements:") {{ setFont(Font.font("Segoe UI", FontWeight.BOLD, 12)); setTextFill(Color.web("#333333")); }},
            requirementsText,
            createButtonBox(registerButton),
            messageLabel
        );

        return form;
    }

    /**
     * Creates a styled text field
     */
    private TextField createStyledTextField(String promptText) {
        TextField field = new TextField();
        field.setPromptText(promptText);
        field.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-padding: 10px;" +
            "-fx-border-color: #d0d0d0;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-border-width: 1.5;" +
            "-fx-background-color: #ffffff;" +
            "-fx-focus-color: #667eea;" +
            "-fx-faint-focus-color: #667eea22;"
        );
        field.setPrefHeight(40);
        
        // Add shadow effect
        DropShadow fieldShadow = new DropShadow();
        fieldShadow.setRadius(4);
        fieldShadow.setOffsetY(2);
        fieldShadow.setColor(Color.web("#00000010"));
        field.setEffect(fieldShadow);
        
        // Add hover effect
        field.setOnMouseEntered(e -> {
            field.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-padding: 10px;" +
                "-fx-border-color: #667eea;" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-border-width: 1.5;" +
                "-fx-background-color: #ffffff;" +
                "-fx-focus-color: #667eea;" +
                "-fx-faint-focus-color: #667eea22;"
            );
        });
        
        field.setOnMouseExited(e -> {
            if (!field.isFocused()) {
                field.setStyle(
                    "-fx-font-size: 13px;" +
                    "-fx-padding: 10px;" +
                    "-fx-border-color: #d0d0d0;" +
                    "-fx-border-radius: 6;" +
                    "-fx-background-radius: 6;" +
                    "-fx-border-width: 1.5;" +
                    "-fx-background-color: #ffffff;" +
                    "-fx-focus-color: #667eea;" +
                    "-fx-faint-focus-color: #667eea22;"
                );
            }
        });
        
        return field;
    }

    /**
     * Creates a password field with visibility toggle and enhanced styling
     */
    private HBox createPasswordField() {
        HBox box = new HBox(5);
        box.setAlignment(Pos.CENTER_LEFT);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-padding: 10px;" +
            "-fx-border-color: #d0d0d0;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-border-width: 1.5;" +
            "-fx-background-color: #ffffff;" +
            "-fx-focus-color: #667eea;" +
            "-fx-faint-focus-color: #667eea22;"
        );
        passwordField.setPrefHeight(40);
        HBox.setHgrow(passwordField, javafx.scene.layout.Priority.ALWAYS);
        
        // Add shadow to password field
        DropShadow fieldShadow = new DropShadow();
        fieldShadow.setRadius(4);
        fieldShadow.setOffsetY(2);
        fieldShadow.setColor(Color.web("#00000010"));
        passwordField.setEffect(fieldShadow);

        Button toggleButton = new Button("👁");
        toggleButton.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-padding: 8px 12px;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-background-color: linear-gradient(180deg, #f0f0f0 0%, #e0e0e0 100%);" +
            "-fx-cursor: hand;" +
            "-fx-border-color: #d0d0d0;" +
            "-fx-border-width: 1;"
        );
        toggleButton.setPrefHeight(40);
        
        // Add shadow to toggle button
        DropShadow buttonShadow = new DropShadow();
        buttonShadow.setRadius(4);
        buttonShadow.setOffsetY(1);
        buttonShadow.setColor(Color.web("#00000015"));
        toggleButton.setEffect(buttonShadow);
        
        // Add hover effect to toggle button
        toggleButton.setOnMouseEntered(e -> {
            toggleButton.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-padding: 8px 12px;" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-background-color: linear-gradient(180deg, #f8f8f8 0%, #e8e8e8 100%);" +
                "-fx-cursor: hand;" +
                "-fx-border-color: #667eea;" +
                "-fx-border-width: 1.5;"
            );
        });
        
        toggleButton.setOnMouseExited(e -> {
            toggleButton.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-padding: 8px 12px;" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-background-color: linear-gradient(180deg, #f0f0f0 0%, #e0e0e0 100%);" +
                "-fx-cursor: hand;" +
                "-fx-border-color: #d0d0d0;" +
                "-fx-border-width: 1;"
            );
        });

        toggleButton.setOnAction(e -> {
            String text = passwordField.getText();
            if ("👁".equals(toggleButton.getText())) {
                // Show password
                TextField visibleField = new TextField(text);
                visibleField.setStyle(
                    "-fx-font-size: 13px;" +
                    "-fx-padding: 10px;" +
                    "-fx-border-color: #d0d0d0;" +
                    "-fx-border-radius: 6;" +
                    "-fx-background-radius: 6;" +
                    "-fx-border-width: 1.5;" +
                    "-fx-background-color: #ffffff;" +
                    "-fx-focus-color: #667eea;" +
                    "-fx-faint-focus-color: #667eea22;"
                );
                visibleField.setPrefHeight(40);
                HBox.setHgrow(visibleField, javafx.scene.layout.Priority.ALWAYS);
                visibleField.setEffect(fieldShadow);
                
                box.getChildren().set(0, visibleField);
                toggleButton.setText("👁‍🗨");
                
                visibleField.textProperty().addListener((obs, old, newVal) -> {
                    passwordField.setText(newVal);
                });
            } else {
                // Hide password
                passwordField.setText(text);
                box.getChildren().set(0, passwordField);
                toggleButton.setText("👁");
            }
        });

        box.getChildren().addAll(passwordField, toggleButton);
        return box;
    }

    /**
     * Creates a styled button with vibrant colors and dynamic effects
     */
    private Button createStyledButton(String text, double width) {
        Button button = new Button(text);
        button.setPrefWidth(width);
        button.setPrefHeight(45);
        
        // Create vibrant gradient for button (Purple -> Violet -> Pink)
        LinearGradient buttonGradient = new LinearGradient(
            0, 0, 0, 1, true,
            javafx.scene.paint.CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#667eea")),
            new Stop(0.5, Color.web("#764ba2")),
            new Stop(1, Color.web("#f093fb"))
        );
        
        // Add drop shadow effect
        DropShadow dropShadow = new DropShadow();
        dropShadow.setRadius(10);
        dropShadow.setOffsetX(0);
        dropShadow.setOffsetY(5);
        dropShadow.setColor(Color.web("#667eea40"));
        button.setEffect(dropShadow);
        
        // Apply gradient background using Java code
        BackgroundFill bgFill = new BackgroundFill(buttonGradient, null, null);
        button.setBackground(new Background(bgFill));
        
        // Set text properties
        button.setStyle(
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 12px 25px;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;" +
            "-fx-focus-color: transparent;" +
            "-fx-faint-focus-color: transparent;"
        );
        
        // Add hover effects with brighter colors
        button.setOnMouseEntered(e -> {
            LinearGradient hoverGradient = new LinearGradient(
                0, 0, 0, 1, true,
                javafx.scene.paint.CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#7c8ff0")),
                new Stop(0.5, Color.web("#8558b8")),
                new Stop(1, Color.web("#ff6fb8"))
            );
            
            BackgroundFill hoverBgFill = new BackgroundFill(hoverGradient, null, null);
            button.setBackground(new Background(hoverBgFill));
            
            // Add vibrant glow effect on hover
            Glow glow = new Glow(0.4);
            button.setEffect(glow);
        });
        
        // Remove glow effect on exit and restore shadow
        button.setOnMouseExited(e -> {
            BackgroundFill normalBgFill = new BackgroundFill(buttonGradient, null, null);
            button.setBackground(new Background(normalBgFill));
            button.setEffect(dropShadow);
        });
        
        // Add click animation
        button.setOnMousePressed(e -> {
            ScaleTransition scaleDown = new ScaleTransition(Duration.millis(100), button);
            scaleDown.setToX(0.92);
            scaleDown.setToY(0.92);
            scaleDown.play();
        });
        
        button.setOnMouseReleased(e -> {
            ScaleTransition scaleUp = new ScaleTransition(Duration.millis(100), button);
            scaleUp.setToX(1.0);
            scaleUp.setToY(1.0);
            scaleUp.play();
        });
        
        return button;
    }

    /**
     * Creates a centered button box
     */
    private HBox createButtonBox(Button button) {
        HBox box = new HBox();
        box.setAlignment(Pos.CENTER);
        box.getChildren().add(button);
        return box;
    }

    /**
     * Shows error message
     */
    private void showError(Label label, String message) {
        label.setText(message);
        label.setTextFill(Color.web("#d32f2f"));
    }

    /**
     * Shows success message
     */
    private void showSuccess(Label label, String message) {
        label.setText(message);
        label.setTextFill(Color.web("#388e3c"));
    }

    /**
     * Returns the root view
     */
    public VBox getView() {
        return rootView;
    }
}
