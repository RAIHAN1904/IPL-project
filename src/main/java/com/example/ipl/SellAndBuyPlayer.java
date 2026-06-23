package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;

import java.io.IOException;

public class SellAndBuyPlayer {
    public Collection collection;
    public Stage stage;
    public Scene previousScene;
    public Button backButton;
    public Button addPlayerButton;
    public Button buyPlayerButton;
    public Button CheckPlayer;
    public Button chectionAuctionButton;
    public TextFlow textFlow;

    public void setCollection(Collection collection) {
        this.collection=collection;
    }

    public void setPlayerScreen(Scene currentScene) {
        this.previousScene=currentScene;
    }

    public void setStage(Stage stage) {
        this.stage=stage;
    }

    public void backManue(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }

    public void AddPlayer(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader= new FXMLLoader(getClass().getResource("addPlayersFxml.fxml"));
            Scene addPlayerScene=new Scene(fxmlLoader.load());

            addPlayersFxml controller=fxmlLoader.getController();
            controller.setCollection(collection);
            controller.setPreviousScene(addPlayerButton.getScene());


            stage.setScene(addPlayerScene);
            stage.show();
        } catch (IOException e) {
            System.out.println("caught error in addplayer function :"+e.getMessage());
        }

    }

       public void CheckAuction(ActionEvent event) {
        try {
            // Load the Login.fxml screen
            FXMLLoader loginLoader = new FXMLLoader(getClass().getResource("Login.fxml"));
            Scene loginScene = new Scene(loginLoader.load());

             // Get the LoginController
            Login loginController = loginLoader.getController();
            loginController.setCollection(collection);
            loginController.setPreviousScene(chectionAuctionButton.getScene());
            loginController.setStage(stage);

            // Set the login screen as the current scene
            stage.setScene(loginScene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void BuyPlayer(ActionEvent event) {
       try{
           FXMLLoader login=new FXMLLoader(getClass().getResource("BuyPlayerLogin.fxml"));
           Scene loginScene = new Scene(login.load());


           BuyPlayerLogin buyPlayerLogin=login.getController();
           buyPlayerLogin.setCollection(collection);
           buyPlayerLogin.setPreviousScene(buyPlayerButton.getScene());
           buyPlayerLogin.setStage(stage);

           stage.setScene(loginScene);
           stage.show();
       }catch (Exception e){
           e.printStackTrace();
       }
    }
}
