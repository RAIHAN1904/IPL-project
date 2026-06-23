package com.example.ipl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class AuctionController {
    public Button backButton;
    public ListView<Player> listView; // Update the type to Player
    // ListView to display player details
    private String clubName;
    private Collection collection;
    private Scene previousScene;
    public Stage stage;

    public void setCollection(Collection collection) {
        System.out.println("I accept collection");
        this.collection = collection;
    }

    public void setPlayerScreen(Scene currentScene) {
        this.previousScene = currentScene;
    }

    public void setStage(Stage stage) {
        this.stage=stage;
        // Optional: Assign the stage if you need it later
    }

    public void backManue(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
    }

    public void setClub(String clubName) {
        this.clubName = clubName;
        System.out.println("I found " + clubName);
    }



    public void sellFunction(Player player,ObservableList<Player>playerlist) {

        try (Socket socket = new Socket("127.0.0.1", 2222);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {

            // Send operation type
            oos.writeObject("sendPlayer");

            // Send player data
            oos.writeObject(player);

            // Read acknowledgment
            String response = (String) ois.readObject();
            System.out.println("Server response: " + response);
            playerlist.remove(player);
            collection.deletePlayer(player);

        } catch (Exception e) {
            System.out.println("Error in sendPlayer: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void showClubsPlayer() {
        // Clear the ListView before adding new players
        listView.getItems().clear();

        // Fetch players from the collection by club name
        ArrayList<Player> players = collection.SearchByClubName(clubName);

        // Debugging: Print the players to console
        for (Player player : players) {
            System.out.println(player);
        }
        ObservableList<Player> playerList = FXCollections.observableArrayList(players);

        // Set a custom cell factory for the ListView
        listView.setCellFactory(new Callback<ListView<Player>, ListCell<Player>>() {
            @Override
            public ListCell<Player> call(ListView<Player> listView) {
                return new ListCell<Player>() {
                    private final Button sellButton = new Button("Sell");

                    @Override
                    protected void updateItem(Player player, boolean empty) {
                        super.updateItem(player, empty);

                        if (empty || player == null) {
                            setText(null);
                            setGraphic(null);
                        } else {
                            // Set the cell text to show player details
                            setText(String.format(
                                    "Name: %s | Position: %s | Age: %d | Jersey Number: %d",
                                    player.getName(), player.getPosition(), player.getAge(), player.getJerseyNumber()
                            ));

                            // Add action to the sell button
                            sellButton.setOnAction(event -> sellFunction(player,playerList));
                            // Set the button as the graphic for the cell
                            setGraphic(sellButton);
                        }
                    }
                };
            }
        });

        // Set the players as items in the ListView
        listView.setItems(playerList);
    }

}
