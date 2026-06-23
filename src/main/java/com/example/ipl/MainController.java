package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MainController {
    public Button SearchPlayers;
    public Button existButton;
    public Button addPlayer;
    public Button searchByClub;

    Collection collection =new Collection();



    @FXML
    private Label welcomeText;
    private System loader;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void SearchPlayers(ActionEvent actionEvent) {
        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchPlayers.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());


            // Get the current stage (window)
            Stage stage = (Stage) SearchPlayers.getScene().getWindow();
            Scene currentScene=SearchPlayers.getScene();
            stage.setScene(searchPlayersScene);



            SearchPlayersController controller = loader.getController();
            controller.setCollection(collection);
            controller.setPlayerScreen(currentScene);
            controller.setStage(stage);


            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void searchByClub(ActionEvent event) {
        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchClubFx.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());


            // Get the current stage (window)
            Stage stage = (Stage) searchByClub.getScene().getWindow();
            Scene currentScene=searchByClub.getScene();
            stage.setScene(searchPlayersScene);



            SearchByClubController controller = loader.getController();
            controller.setCollection(collection);
            controller.setPlayerScreen(currentScene);
            controller.setStage(stage);


            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void addPlayer(ActionEvent event) {
        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SellAndBuyPlayer.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());


            // Get the current stage (window)
            Stage stage = (Stage) addPlayer.getScene().getWindow();
            Scene currentScene=addPlayer.getScene();
            stage.setScene(searchPlayersScene);



            SellAndBuyPlayer controller = loader.getController();
            controller.setCollection(collection);
            controller.setPlayerScreen(currentScene);
            controller.setStage(stage);


            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void ExistSystem(ActionEvent event) {
        collection.exit();
       System.exit(0);
    }
}