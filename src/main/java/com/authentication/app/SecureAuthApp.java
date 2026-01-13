package com.authentication.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import com.authentication.ui.LoginController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main JavaFX Application for Secure Authentication System
 */
public class SecureAuthApp extends Application {
    private static final Logger logger = LoggerFactory.getLogger(SecureAuthApp.class);

    @Override
    public void start(Stage primaryStage) {
        try {
            logger.info("Starting Secure Authentication System");
            
            // Create and display the login screen
            LoginController loginController = new LoginController();
            Scene scene = new Scene(loginController.getView(), 700, 800);
            
            primaryStage.setTitle("Secure Authentication System");
            primaryStage.setScene(scene);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(500);
            primaryStage.setMinHeight(600);
            primaryStage.setMaxWidth(1200);
            primaryStage.setMaxHeight(1000);
            primaryStage.show();
            
            logger.info("Application started successfully");
        } catch (Exception e) {
            logger.error("Error starting application", e);
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
