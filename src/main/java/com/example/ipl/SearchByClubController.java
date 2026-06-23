package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class SearchByClubController {
    public Button maximumSalaryButton;
    public Button maximumAgeButton;
    public Button maximumHeightButton;
    public Button totalYearlySalaryButton;
    public Button backButton;
    public Collection collection;
    public Stage stage;
    public Scene previousScene;


    public void setCollection(Collection collection) {
        this.collection=collection;
    }

    public void setPlayerScreen(Scene currentScene) {
        this.previousScene=currentScene;
    }

    public void setStage(Stage stage) {
        this.stage=stage;
    }

    public void MaximumAge(ActionEvent event) {
        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchByAgeInClubFx.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());


            // Get the current stage (window)
            Stage stage = (Stage) maximumAgeButton.getScene().getWindow();
            Scene currentScene=maximumAgeButton.getScene();
            stage.setScene(searchPlayersScene);


            SearchByAgeInClubFx controller = loader.getController();
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);
            controller.setStage(stage);


            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void maximumSalary(ActionEvent event) {
        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("maximumSalaryFxml.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());


            // Get the current stage (window)
            Stage stage = (Stage) maximumSalaryButton.getScene().getWindow();
            Scene currentScene=maximumSalaryButton.getScene();
            stage.setScene(searchPlayersScene);


            maximumSalaryController controller = loader.getController();
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);
            controller.setStage(stage);


            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void maximumHeight(ActionEvent event) {
        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("maxHeight.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());


            // Get the current stage (window)
            Stage stage = (Stage) maximumSalaryButton.getScene().getWindow();
            Scene currentScene=maximumSalaryButton.getScene();
            stage.setScene(searchPlayersScene);


            maxHeight controller = loader.getController();
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);
            controller.setStage(stage);


            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void BackManu(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }

    public void TotalYearlySalary(ActionEvent event) {

        try {
            // Load the SearchPlayers.fxml screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("totalSalary.fxml"));
            Scene searchPlayersScene = new Scene(loader.load());



            Stage stage = (Stage) totalYearlySalaryButton.getScene().getWindow();
            Scene currentScene=totalYearlySalaryButton.getScene();
             stage.setScene(searchPlayersScene);


            totalSalary controller = loader.getController();
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);



            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
