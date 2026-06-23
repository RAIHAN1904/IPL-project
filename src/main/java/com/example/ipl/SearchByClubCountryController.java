package com.example.ipl;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;

public class SearchByClubCountryController {
    @FXML public TextField clubNameTextField;
    @FXML public TextField countryNameTextField;
    @FXML public Button searchButton;
    @FXML public Button resetButton;
    @FXML public ListView<String> myListView;
    @FXML public ImageView playerImageView;  // Assuming you want to show the player's image
    @FXML private Label playerNameLabel, country, age, height, club, Position, jerseyNumber, Salary;
    public Button backButton;

    private Collection collection;
    private Scene previousScene;
    private Stage stage;

    // Setters for Collection, Scene, and Stage
    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setPreviousScene(Scene currentScene) {
        this.previousScene = currentScene;
    }

    public void setStage(Stage currentStage) {
        this.stage = currentStage;
    }

    // Method to reset the fields
    public void resetFields(ActionEvent actionEvent) {
        countryNameTextField.clear();
        clubNameTextField.clear();
        myListView.getItems().clear();
        playerNameLabel.setText("Name: ");
        country.setText("Country: ");
        age.setText("Age: ");
        height.setText("Height: ");
        club.setText("Club: ");
        Position.setText("Position: ");
        jerseyNumber.setText("Jersey Number: ");
        Salary.setText("Weekly Salary: ");
        playerImageView.setImage(null);
    }

    // Method to search by country and club, and populate ListView with players
    public void searchByCountryAndClub(ActionEvent actionEvent) {
        String country = countryNameTextField.getText();
        String club = clubNameTextField.getText();
        ArrayList<Player> players = collection.searchByClubAndCountry(country, club);

        // Clear the ListView and show message if no players found
        myListView.getItems().clear();
        if (players.isEmpty()) {
            playerNameLabel.setText("No player found");
            myListView.getItems().add("No players found.");
            playerImageView.setImage(new Image(new File("src/main/resources/Image/notfound.jpg").toURI().toString()));
        } else {
            for (Player player : players) {
                myListView.getItems().add(player.getName());
            }
        }
    }

    // Initialize the ListView and add a selection listener
    @FXML
    public void initialize() {
        myListView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String selectedPlayerName) {
                if (selectedPlayerName != null && !selectedPlayerName.equals("No players found.")) {
                    displayPlayerDetails(selectedPlayerName);
                }
            }
        });
    }

    // Method to display player details based on selection
    private void displayPlayerDetails(String selectedPlayerName) {
        Player selectedPlayer = collection.searchByName(selectedPlayerName);

        if (selectedPlayer != null) {
            // Display the player details
            playerNameLabel.setText("Name: " + selectedPlayer.getName());
            country.setText("Country: " + selectedPlayer.getCountry());
            age.setText("Age: " + selectedPlayer.getAge());
            height.setText("Height: " + selectedPlayer.getHeight());
            club.setText("Club: " + selectedPlayer.getClub());
            Position.setText("Position: " + selectedPlayer.getPosition());
            jerseyNumber.setText("Jersey Number: " + selectedPlayer.getJerseyNumber());
            Salary.setText("Weekly Salary: " + selectedPlayer.getSalary());

            // Display the player's image (if available)
            String imagePath = "src/main/resources/Image/" + selectedPlayer.getName().toLowerCase() + ".jpg";
            File imageFile = new File(imagePath);

            if (imageFile.exists()) {
                Image playerImage = new Image(imageFile.toURI().toString());
                playerImageView.setImage(playerImage);
            } else {
                String path = "src/main/resources/Image/image.jpg";
                File imgFile = new File(path);
                Image img = new Image(imgFile.toURI().toString());
                playerImageView.setImage(img);
            }
        } else {
            // Show 'Player not found' message
            playerNameLabel.setText("Player not found.");
            country.setText("Country: ");
            age.setText("Age: ");
            height.setText("Height: ");
            club.setText("Club: ");
            Position.setText("Position: ");
            jerseyNumber.setText("Jersey Number: ");
            Salary.setText("Weekly Salary: ");
            playerImageView.setImage(new Image(new File("src/main/resources/Image/notfound.jpg").toURI().toString()));
        }
    }

    public void backButton(ActionEvent actionEvent) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }
}
