package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SearchPlayersController {
    public Button byClubsAndCountryButton;
    public Button byPlayerNameButton;
    public Button bySalaryRangeButton;
    public Button byCountryWisePlayerCountButton;
    public Button backToMainButton;
    public Stage stage;
    public TextField nameField;
    public Label resultLabel;
    public Button searchButton;
    public Button backButton;
    public TextField playerNameTextField;
   public ImageView searchPlayersScreen;
    public Scene previousScene;
    public Button SearchByPosition;

    public void setStage(Stage stage) {
        this.stage=stage;
    }

    public Collection collection;

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void byClubsAndCountry(ActionEvent actionEvent) {
        try {
            // Load the SearchPByName.fxml screen
            FXMLLoader SearchByClubCountry = new FXMLLoader(getClass().getResource("SearchByClubCountry.fxml"));
            Scene searchPlayersScene = new Scene(SearchByClubCountry.load());

            // Get the current stage (window) from the button that was clicked
            Stage currentStage = (Stage) byClubsAndCountryButton.getScene().getWindow();
            Scene currentScene = byClubsAndCountryButton.getScene();

            // Set the new scene for the current stage
            currentStage.setScene(searchPlayersScene);

            // Get the controller of the new screen (which should be searchByNameController)
            SearchByClubCountryController controller=   SearchByClubCountry.getController();                   ;

            // Pass the collection instance to the new controller
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);

            // Pass the current stage to the new controller (for back functionality)
            controller.setStage(currentStage);

            // Show the new stage (window)
            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    public void bySalaryRange(ActionEvent actionEvent) {
        try {
            // Load the SearchPByName.fxml screen
            FXMLLoader bySalaryRange = new FXMLLoader(getClass().getResource("BySalary.fxml"));
            Scene bySalaryRangeScene = new Scene(bySalaryRange.load());

            // Get the current stage (window) from the button that was clicked
            Stage currentStage = (Stage) bySalaryRangeButton.getScene().getWindow();
            Scene currentScene = bySalaryRangeButton.getScene();

            // Set the new scene for the current stage
            currentStage.setScene(bySalaryRangeScene);

            // Get the controller of the new screen (which should be searchByNameController)
            BySalaryController controller = bySalaryRange.getController();

            // Pass the collection instance to the new controller
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);

            // Pass the current stage to the new controller (for back functionality)
            controller.setStage(currentStage);

            // Show the new stage (window)
            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public void backToMainMenu(ActionEvent actionEvent){
    Stage stage=(Stage)backToMainButton.getScene().getWindow();
    stage.setScene(previousScene);
    }
    public void byCountryWisePlayerCount(ActionEvent actionEvent) {

        try {
            // Load the SearchPByName.fxml screen
            FXMLLoader showCountryWisePlayer = new FXMLLoader(getClass().getResource("CountryWisePlayerCount.fxml"));
            Scene CountryWisePlayerScene = new Scene(showCountryWisePlayer.load());

            // Get the current stage (window) from the button that was clicked
            Stage currentStage = (Stage) byCountryWisePlayerCountButton.getScene().getWindow();
            Scene currentScene = byCountryWisePlayerCountButton.getScene();

            // Set the new scene for the current stage
            currentStage.setScene(CountryWisePlayerScene);

            // Get the controller of the new screen (which should be searchByNameController)
            CountryWisePlayerController controller = showCountryWisePlayer.getController();

            // Pass the collection instance to the new controller
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);

            // Pass the current stage to the new controller (for back functionality)
            controller.setStage(currentStage);

            // Show the new stage (window)
            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void setPlayerScreen(Scene currentScene) { this.previousScene=currentScene;
    }
    public void byPlayerName(ActionEvent actionEvent) {
        try {
            // Load the SearchPByName.fxml screen
            FXMLLoader searchByNameLoader = new FXMLLoader(getClass().getResource("SearchPByName.fxml"));
            Scene searchPlayersScene = new Scene(searchByNameLoader.load());

            // Get the current stage (window) from the button that was clicked
            Stage currentStage = (Stage) byPlayerNameButton.getScene().getWindow();
            Scene currentScene = byPlayerNameButton.getScene();

            // Set the new scene for the current stage
            currentStage.setScene(searchPlayersScene);

            // Get the controller of the new screen (which should be searchByNameController)
            searchByNameController controller = searchByNameLoader.getController();

            // Pass the collection instance to the new controller
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);

            // Pass the current stage to the new controller (for back functionality)
            controller.setStage(currentStage);

            // Show the new stage (window)
            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void SearchByPosition(ActionEvent actionEvent) {
        try {
            // Load the SearchPByName.fxml screen
            FXMLLoader searchByPosition = new FXMLLoader(getClass().getResource("ByPosition.fxml"));
            Scene searchPlayersScene = new Scene(searchByPosition.load());

            // Get the current stage (window) from the button that was clicked
            Stage currentStage = (Stage) SearchByPosition.getScene().getWindow();
            Scene currentScene = SearchByPosition.getScene();

            // Set the new scene for the current stage
            currentStage.setScene(searchPlayersScene);

            // Get the controller of the new screen (which should be searchByNameController)
            PositionController  controller = searchByPosition.getController();

            // Pass the collection instance to the new controller
            controller.setCollection(collection);
            controller.setPreviousScene(currentScene);

            // Pass the current stage to the new controller (for back functionality)
            controller.setStage(currentStage);

            // Show the new stage (window)
            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


