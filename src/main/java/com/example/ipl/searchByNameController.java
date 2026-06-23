package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;

public class searchByNameController {

    public Label country;
    public Label age;
    public Label club;
    public Label Position;
    public Label height;
    public Label jerseyNumber;
    public Label Salary;
    public Button ResetButton;
    @FXML
    private TextField playerNameTextField;
    @FXML
    private Button searchButton;
    @FXML
    private Button backButton;
    @FXML
    private Pane searchByNameScreen;
    @FXML
    private Label playerNameLabel;
    @FXML
    private ImageView playerImageView;

    private  Collection collection;
    public Stage stage;

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Scene previousScene;

    public void setPreviousScene(Scene previousScene) {
        this.previousScene = previousScene;
    }

    public void searchByName() {
        String playerName = playerNameTextField.getText();
        Player player = collection.searchByName(playerName);
        

        if (player != null) {
            // Display player details
            playerNameLabel.setText("Name : "+playerName);
            country.setText("Country : "+player.getCountry());
            age.setText(String.valueOf("Age : "+ player.getAge()));
            height.setText(String.valueOf("Height : " +player.getHeight()));
            club.setText("Club : "+ player.getClub());
            Position.setText("Position : "+ player.getPosition());
            jerseyNumber.setText(String.valueOf("JerseyNumber : "+ player.getJerseyNumber()));
            Salary.setText("Salary : "+ String.valueOf(player.getSalary()));

            System.out.println("Searching for player: " + player.getName());

            // Construct the path to the player's image
            String imagePath = "src/main/resources/Image/" + playerName.toLowerCase() + ".jpg";
            File imageFile = new File(imagePath);

            if (imageFile.exists()) { //imageFile.exists()
                Image playerImage = new Image(imageFile.toURI().toString());
                playerImageView.setImage(playerImage);
            } else {
                // Handle missing image
                String path="src/main/resources/Image/image.jpg";
                File imgFile=new File(path);
                Image img=new Image(imgFile.toURI().toString());
                playerImageView.setImage(img);
               // playerNameLabel.setText(playerName + " (Image not found)");
            }
        } else {
            // Handle player not found
            playerNameLabel.setText("Player not found.");
            String path = "src/main/resources/Image/notfound.jpg";
            File imgFile = new File(path);
            Image img = new Image(imgFile.toURI().toString());
            playerImageView.setImage(img);
        }
    }

    public void backToPrevious() {
        if (previousScene != null) {
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(previousScene); // Switch back to the previous scene
        } else {
            System.err.println("Previous scene is not set!");
        }
    }

    public void ResetTest(ActionEvent actionEvent) {
        playerNameTextField.clear();

    }
}
