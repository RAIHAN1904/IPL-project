package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.controlsfx.control.textfield.TextFields;

import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class maximumSalaryController {

    @FXML
    public Button backButton;
    @FXML
    public Button searchButton;
    @FXML
    public Button resetButton;

    @FXML
    public Label salary;
    @FXML
    public Label jerseyNumber;
    @FXML
    public Label club;
    @FXML
    public Label position;
    @FXML
    public Label name;
    @FXML
    public Label age;
    @FXML
    public Label country;
    @FXML
    public Label height;

    @FXML
    public TextField textField; // TextField for club input

    @FXML
    public Stage stage;
    @FXML
    public Scene previousScene;
    @FXML
    public Collection collection; // Collection to hold club data
    @FXML
    private ImageView playerImageView;

    // Back button functionality
    public void backButton(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }

    // Set the collection and initialize autocomplete
    public void setCollection(Collection collection) {
        this.collection=collection;
    }


    public void setPreviousScene(Scene currentScene) {
        this.previousScene = currentScene;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    // Reset the TextField and all labels
    public void resetFunction(ActionEvent event) {
        textField.clear(); // Clear the TextField

        name.setText("Name :");
        country.setText("Country :");
        age.setText("Age :");
        height.setText("Height :");
        club.setText("Club :");
        position.setText("Position :");
        jerseyNumber.setText("JerseyNumber :");
        salary.setText("Salary :");

        playerImageView.setImage(null);
    }

    // Search for the player with the max age in the entered club
    public void search(ActionEvent event) {
        String clubName = textField.getText().trim(); // Get input and trim spaces

        // Check for empty input
        if (clubName.isEmpty()) {
            showAlert("Input Error", "Club name cannot be empty. Please enter a club name.");
            return;
        }

        // Check if club exists
        if (!collection.isExistThisClub(clubName)) {
            showAlert("Search Error", "No club found with the name \"" + clubName + "\".");
            return;
        }

        // Fetch the player details
        Player player = collection.getMaxSalaryOfClub(clubName);

        // Populate the fields with player data
        name.setText("Name :" + player.getName());
        country.setText("Country :" + player.getCountry());
        age.setText("Age :" + player.getAge());
        height.setText("Height :" + player.getHeight());
        club.setText("Club :" + player.getClub());
        position.setText("Position :" + player.getPosition());
        jerseyNumber.setText("JerseyNumber :" + player.getJerseyNumber());
        salary.setText("Salary :" + player.getSalary());

        // Set player image
        String imagePath = "src/main/resources/Image/" + player.getName().toLowerCase() + ".jpg";
        File imageFile = new File(imagePath);

        if (imageFile.exists()) {
            Image playerImage = new Image(imageFile.toURI().toString());
            playerImageView.setImage(playerImage);
        } else {
            // Default image if player's image is not found
            String defaultPath = "src/main/resources/Image/image.jpg";
            File defaultImageFile = new File(defaultPath);
            Image defaultImage = new Image(defaultImageFile.toURI().toString());
            playerImageView.setImage(defaultImage);
        }
    }

    // Helper method to show an alert
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Initialize method called by JavaFX
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Initializing SearchByAgeInClubFx...");
        // Do nothing here; autocomplete logic is handled in setCollection()
    }
}
