package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.File;

public class PlayerDetailsController {
    public Player player;
    public Button backButton;
    public Label jerseyNumber;
    public Label position;
    public Label height;
    public Label club;
    public Label country;
    public Label salary;
    public Label name;
    public Label age;
    @FXML
    private GridPane gridPane;

    public Scene previousScene;
    public ImageView playerImageView;
    public Stage stage;

    public void setPlayer(Player player) {
        this.player=player;
        System.out.println("accept "+player.getName());
    }

    public void PlayerDetails() {
        if (player == null) {
            System.err.println("Player object is null.");
            return;
        }

        try {
            System.out.println("Displaying details for player: " + player.getName());

            // Set the details to the UI elements
            name.setText(player.getName());
            country.setText(player.getCountry());
            age.setText(String.valueOf(player.getAge()));
            height.setText(String.valueOf(player.getHeight()));
            club.setText(player.getClub());
            position.setText( player.getPosition());
            jerseyNumber.setText(String.valueOf( player.getJerseyNumber()));
            salary.setText(String.valueOf(player.getSalary()));

            // Load the player's image
            String imagePath = "src/main/resources/Image/" + player.getName().toLowerCase() + ".jpg";
            File imageFile = new File(imagePath);

            if (imageFile.exists()) {
                Image playerImage = new Image(imageFile.toURI().toString());
                playerImageView.setImage(playerImage);
            } else {
                System.err.println("Image not found for player: " + player.getName());
                String fallbackPath = "src/main/resources/Image/image.jpg";
                File fallbackImageFile = new File(fallbackPath);
                Image fallbackImage = new Image(fallbackImageFile.toURI().toString());
                playerImageView.setImage(fallbackImage);
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error displaying player details: " + e.getMessage());
        }
    }




    public void backButton(ActionEvent actionEvent) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }

    public void setPreviousScene(Scene scene) {
        this.previousScene=scene;
    }


    public void setStage(Stage currentStage) {
        this.stage=currentStage;
    }
}
