package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

public class SignIn {

    public Button submitButton;
    public Button backButton;

    @FXML
    private TextField clubNameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    private Scene previousScene;
    private Stage stage;
    public Collection collection;

    @FXML
    public void handleSubmit(ActionEvent event) {
        String clubName = clubNameField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (clubName.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Error", "All fields are required.");
        } else if (!password.equals(confirmPassword)) {
            showAlert("Error", "Passwords do not match.");
        }else if(!collection.isExistThisClub(clubName)){
            showAlert("Error","Can not allow this club name");
        }
        else {
            // Simulate successful registration
            showAlert("Success", "Account created successfully!");

            collection.Settings(clubName.toLowerCase(),password);
            goBackToLogin(null);
        }
    }

    @FXML
    public void goBackToLogin(ActionEvent event) {
        if (previousScene != null) {
            stage.setScene(previousScene);
        }
    }

    public void setPreviousScene(Scene scene) {
        this.previousScene = scene;
    }


    public void setStage(Stage stage) {
        this.stage = stage;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setCollection(Collection collection) {
        this.collection=collection;
    }
}
