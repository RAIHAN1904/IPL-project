package com.example.ipl;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class PlayerCardController {
    @FXML private ImageView playerImage;
    @FXML private Label playerName;
    @FXML private Button viewDetailsButton;
    public Scene previousScene;
    public Stage stage;

    public Player player;

    public PositionController positionController;

    // Method to set the player details in the card
    public void setPlayer(Player player, PositionController positionController) {
        this.player = player;
        this.positionController = positionController;

        // Set the player's name
        playerName.setText(player.getName());

        // Load the player's image
        String imagePath = "src/main/resources/Image/" + player.getName().toLowerCase() + ".jpg";
        File imageFile = new File(imagePath);
        if (imageFile.exists()) {
            playerImage.setImage(new Image(imageFile.toURI().toString()));
        } else {
            // Default image if player's image is not found
            String defaultImagePath = "src/main/resources/Image/image.jpg";
            playerImage.setImage(new Image(new File(defaultImagePath).toURI().toString()));
        }

         //Set action for "View Details" button
        viewDetailsButton.setOnAction(event -> positionController.viewDetails(player));

    }

    public void viewDetails(ActionEvent actionEvent) {



    }




    public void setPreviousScene(Scene scene) {
        this.previousScene=scene;
    }
    public void setStage(Stage currentStage) {
        this.stage=currentStage;
    }
}
