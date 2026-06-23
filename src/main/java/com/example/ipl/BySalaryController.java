package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

public class BySalaryController {

    @FXML
    public TextField minSalaryField;

    @FXML
    public TextField maxSalaryField;

    @FXML
    public Button searchButton;

    @FXML
    public ListView<String> playerListView;

    @FXML
    public ImageView playerPhotoView; // ImageView for displaying the player's photo

    @FXML
    public Button resetButton;

    @FXML
    public Button backButton;

    public Collection collection;
    public Stage stage;
    public Scene previousScene;

    private List<Player> currentPlayers; // Store the fetched players for selection tracking

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    @FXML
    public void onSearchButtonClicked(ActionEvent event) {
        try {
            int minSalary = Integer.parseInt(minSalaryField.getText());
            int maxSalary = Integer.parseInt(maxSalaryField.getText());

            currentPlayers = collection.SearchBySalaryRange(minSalary, maxSalary);

            if (currentPlayers.isEmpty()) {
                showAlert("No Players Found", "No players found within the specified salary range.");
                playerListView.getItems().clear();
                playerPhotoView.setImage(null); // Clear the photo
            } else {
                List<String> playerDetails = currentPlayers.stream()
                        .map(player -> String.format(
                                "%s - %s - Age: %d - Height: %.1f - Club: %s - Position: %s - Jersey: %d - Salary: %d",
                                player.getName(), player.getCountry(), player.getAge(), player.getHeight(),
                                player.getClub(), player.getPosition(), player.getJerseyNumber(), player.getSalary()))
                        .collect(Collectors.toList());

                playerListView.getItems().setAll(playerDetails);

                // Add selection listener to display player photos
                playerListView.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
                    if (newVal.intValue() >= 0) {
                        Player selectedPlayer = currentPlayers.get(newVal.intValue());
                        String imagePath = "src/main/resources/Image/" + selectedPlayer.getName().toLowerCase() + ".jpg";
                        File imageFile = new File(imagePath);
                        if (imageFile.exists()) {
                            Image playerImage = new Image(imageFile.toURI().toString());
                            playerPhotoView.setImage(playerImage);
                        } else {
                            String path = "src/main/resources/Image/image.jpg";
                            File imgFile = new File(path);
                            Image img = new Image(imgFile.toURI().toString());
                            playerPhotoView.setImage(img);
                        }; // Load photo from file

                    }
                });
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numbers for salary.");
        }
    }

    @FXML
    public void resetButton(ActionEvent event) {
        minSalaryField.clear();
        maxSalaryField.clear();
        playerListView.getItems().clear();
        playerPhotoView.setImage(null);
    }

    @FXML
    public void backButton(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setPreviousScene(Scene currentScene) {
        this.previousScene = currentScene;
    }

    public void setStage(Stage currentStage) {
        this.stage = currentStage;
    }
}
