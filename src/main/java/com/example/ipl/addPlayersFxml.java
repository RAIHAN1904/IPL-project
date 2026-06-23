package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class addPlayersFxml {
    public HBox nameContainer;
    public HBox countryContainer;
    public HBox ageContainer;
    public HBox clubContainer;
    public HBox heightContainer;
    public HBox positionContainer;
    public HBox jerseyNumberContainer;
    public HBox salaryContainer;

    public Button backButton;
    public Button submitButton;
    public Collection collection;
    public Scene previousScene;

    // TextField variables for easy reference
    private TextField nameField, countryField, ageField, clubField, heightField, positionField, jerseyNumberField, salaryField;

    public void initialize() {
        // Initialize all text fields with erase buttons
        nameField = createTextFieldWithErase("Enter player name", nameContainer);
        countryField = createTextFieldWithErase("Enter player country", countryContainer);
        ageField = createTextFieldWithErase("Enter player age", ageContainer);
        clubField = createTextFieldWithErase("Enter player club", clubContainer);
        heightField = createTextFieldWithErase("Enter player height", heightContainer);
        positionField = createTextFieldWithErase("Enter player position", positionContainer);
        jerseyNumberField = createTextFieldWithErase("Enter player jersey number", jerseyNumberContainer);
        salaryField = createTextFieldWithErase("Enter player salary", salaryContainer);
    }

    private TextField createTextFieldWithErase(String promptText, HBox container) {
        // Create the TextField
        TextField textField = new TextField();
        textField.setPromptText(promptText);

        // Create the erase button (cross icon ❌)
        Button eraseButton = new Button("❌");
        eraseButton.setStyle("-fx-background-color: transparent; -fx-cursor: hand;-fx-text-fill: red;");
        eraseButton.setVisible(false); // Initially hidden

        // Show or hide the erase button based on text field content
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            eraseButton.setVisible(!newValue.isEmpty());
        });

        // Clear the text field when the erase button is clicked
        eraseButton.setOnAction(event -> textField.clear());

        // Add the TextField and erase button to the HBox container
        container.getChildren().addAll(textField, eraseButton);
        container.setSpacing(5);
        container.setAlignment(Pos.CENTER_LEFT);

        return textField;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setPreviousScene(Scene scene) {
        this.previousScene = scene;
    }

    public void submitFunction(ActionEvent event) {
        try {
            // Collect data from the TextFields
            String playerName = nameField.getText().trim();
            String playerCountry = countryField.getText().trim();
            String playerClub = clubField.getText().trim();
            String playerPosition = positionField.getText().trim();

            // Validate numeric fields
            int playerAge = Integer.parseInt(ageField.getText().trim());
            int playerJerseyNumber = Integer.parseInt(jerseyNumberField.getText().trim());
            double playerHeight = Double.parseDouble(heightField.getText().trim());
            int playerSalary = Integer.parseInt(salaryField.getText().trim());

            // Input validation
            if (playerName.isEmpty() || playerCountry.isEmpty() || playerClub.isEmpty() || playerPosition.isEmpty()) {
                System.out.println("All text fields must be filled.");
                showAlert("Invalid Input","All text fields must be filled.");
                return;
            }if(collection.isExistThisName(playerName)){
                showAlert("Error","Already exist this player in your collection.Try Again!!");
                return;
            }

            // Create a new Player object
            Player newPlayer = new Player(playerName, playerCountry, playerAge, playerHeight, playerClub, playerPosition, playerJerseyNumber, playerSalary);

            // Add the player to the collection
           collection.addPlayer(newPlayer);
           for(Player p: collection.players) System.out.println(p);

            // Confirm submission
            showAlert("Success", "Player added successfully!");

            // Clear the input fields after submission
            nameField.clear();
            countryField.clear();
            ageField.clear();
            clubField.clear();
            heightField.clear();
            positionField.clear();
            jerseyNumberField.clear();
            salaryField.clear();
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numeric values for age, height, jersey number, and salary.");
        } catch (Exception e) {
            showAlert("Error", "An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showAlert(String title,String massage){
        Alert alert=new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(massage);
        alert.showAndWait();
    }

    public void backManue(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }
}
