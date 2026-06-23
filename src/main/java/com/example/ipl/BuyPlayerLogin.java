package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class BuyPlayerLogin {

    @FXML
    private TextField clubNameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Button resetButton;

    @FXML
    private Button signInButton;

    @FXML
    private Button backButton;

    private Scene previousScene;
    private Stage stage;
    private Collection collection;

    // Handle Login
    @FXML
    public void validateLogin(ActionEvent event) {
        String clubName = clubNameField.getText();
        String password = passwordField.getText();

        if (collection.setting.containsKey(clubName.toLowerCase())) {
            if (collection.setting.get(clubName.toLowerCase()).equalsIgnoreCase(password)) {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("BuyPlayer.fxml"));
                    Scene auctionScene = new Scene(loader.load());

                    BuyPlayer auctionController = loader.getController();
                    auctionController.setCollection(collection);
                    auctionController.setClub(clubName);
                    auctionController.setPreviousScene(stage.getScene());
                    auctionController.showClubsPlayer();
//                    auctionController.ReceiveData();
//                    auctionController.showPlayers();

                    stage.setScene(auctionScene);

                } catch (Exception e) {
                    e.printStackTrace();
                    showAlert("Error", "Unable to load the AuctionController scene.");
                }
            } else {
                showAlert("Login Error", "Invalid password. Please try again.");
            }
        } else {
            showAlert("Login Error", "Club name not found. Please check your entry or sign up.");
        }

    }

    // Handle Sign In
    @FXML
    public void SignIn(ActionEvent event) {
        try {
            // Load the SignIn.fxml file
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SignIn.fxml"));
            Scene signInScene = new Scene(loader.load());


            // Get the SignIn controller instance
            SignIn signInController = loader.getController();
            signInController.setCollection(collection);
            signInController.setStage(stage);
            signInController.setPreviousScene(stage.getScene());


            // Set the scene to the sign-in screen
            stage.setScene(signInScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Unable to load the SignIn scene.");
        }
    }

    @FXML
    public void ResetText(ActionEvent event) {
        clubNameField.clear();
        passwordField.clear();
    }

    @FXML
    public void goBack(ActionEvent event) {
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

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
