package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class PositionController {
    public Button backButton;
    public  Scene previousScene;
    public  Stage stage;
    @FXML
    private ScrollPane scrollPane; // ScrollPane for sliding/swiping behavior
    @FXML
    private HBox cardContainer; // HBox to hold player cards
    @FXML
    private TextField PositionTextfield; // Input field for position
    @FXML
    private Button searchbyPosition; // Search button
    @FXML
    private Button resetButton; // Reset button

    private Collection collection; // Collection of players

    // Setters for Collection, Scene, and Stage
    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    // Method to search players by position
    @FXML
    void searchByPosition() {
        String position = PositionTextfield.getText().toLowerCase(); // Get the position input
        ArrayList<Player> players = collection.SearchByPosition(position); // Search players by position

        if (players != null && !players.isEmpty()) {
            populateCardContainer(players); // Populate the cards
        } else {
            cardContainer.getChildren().clear(); // Clear the container if no players found
            Label noPlayersLabel = new Label("No players found for the given position.");
            noPlayersLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: red;");
            cardContainer.getChildren().add(noPlayersLabel);
        }
    }

    // Method to populate the HBox with player cards
    private void populateCardContainer(ArrayList<Player> players) {
        cardContainer.getChildren().clear(); // Clear existing content

        for (Player player : players) {
            try {
                // Load the player card FXML
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ipl/PlayerCard.fxml"));
                VBox card = loader.load();

                // Get the controller and set player data
                PlayerCardController cardController = loader.getController();
                cardController.setPlayer(player, this);
                cardController.setPreviousScene(this.stage.getScene());

                // Add the card to the card container
                cardContainer.getChildren().add(card);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Method to display player details
//    public void viewDetails(Player player) {
//
//    }






    // Method to reset the input and clear the card container
    @FXML
    public void resetText() {
        PositionTextfield.clear(); // Clear the input field
        cardContainer.getChildren().clear(); // Clear the cards
    }

    public void setStage(Stage currentStage) {
        this.stage=currentStage;
    }

    public void setPreviousScene(Scene currentScene) {
        this.previousScene=currentScene;
    }

    public void backButton(ActionEvent actionEvent) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }


    public void viewDetails(Player player) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/ipl/PlayerDetails.fxml"));
            Pane playerDetailsRoot = loader.load();

            PlayerDetailsController playerDetailsController = loader.getController();

            playerDetailsController.setPlayer(player);
            playerDetailsController.setPreviousScene(stage.getScene());
            playerDetailsController.setStage(stage);
            playerDetailsController.PlayerDetails();

            Scene playerDetailsScene = new Scene(playerDetailsRoot);
            stage.setScene(playerDetailsScene);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to load PlayerDetails.fxml.");
        }
    }
}
