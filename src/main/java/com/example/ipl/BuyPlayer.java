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


import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class BuyPlayer {

    public Button backButton;
    public ListView<Player> listView; // Updated with generic type
    private Scene previousScene;
    private String clubName;
    private Collection collection;

    public void setCollection(Collection collection) {
        this.collection = collection;
    }

    public void setClub(String clubName) {
        this.clubName = clubName;
    }

    public void setPreviousScene(Scene scene) {
        this.previousScene = scene;
    }

    public void BackMenu(ActionEvent event) {
        Stage stage = (Stage) backButton.getScene().getWindow();
        stage.setScene(previousScene);
        //showClubsPlayer();
    }


    public void showClubsPlayer() {
        listView.getItems().clear();

        Task<ArrayList<Player>> fetchPlayersTask = new Task<>() {
            @Override
            protected ArrayList<Player> call() throws Exception {
                ArrayList<Player> players = new ArrayList<>();
                boolean isNewData = false;

                // Fetch data from server
                try (Socket socket = new Socket("127.0.0.1", 2222);
                     ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                     ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {

                    oos.writeObject("getPlayers");
                    oos.writeObject(clubName);

                    while (true) {
                        Object obj = ois.readObject();
                        if (obj instanceof Player) {
                            players.add((Player) obj);
                            isNewData = true; // Indicate that new data was fetched
                        } else {
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error fetching players from server: " + e.getMessage());
                }

                // If new data is fetched, merge it with existing file data
                if (isNewData) {
                    ArrayList<Player> existingPlayers = new ArrayList<>();
                    try (ObjectInputStream fileIn = new ObjectInputStream(new FileInputStream("auctionPlayers.txt"))) {
                        existingPlayers = (ArrayList<Player>) fileIn.readObject();
                    } catch (FileNotFoundException e) {
                        System.out.println("No existing file found. Creating a new one.");
                    } catch (Exception e) {
                        System.err.println("Error reading existing players from file: " + e.getMessage());
                    }

                    // Merge new players with existing players
                    for (Player player : players) {
                        if (!existingPlayers.contains(player)) { // Avoid duplicates
                            existingPlayers.add(player);
                        }
                    }

                    // Save merged data back to the file
                    try (ObjectOutputStream fileOut = new ObjectOutputStream(new FileOutputStream("auctionPlayers.txt"))) {
                        fileOut.writeObject(existingPlayers);
                    } catch (Exception e) {
                        System.err.println("Error saving players to file: " + e.getMessage());
                    }

                    return existingPlayers;
                } else {
                    System.out.println("No new data from the server.");
                }

                return players;
            }
        };

        fetchPlayersTask.setOnSucceeded(event -> {
            ArrayList<Player> players = new ArrayList<>();

            // Read all players from the file
            try (ObjectInputStream fileIn = new ObjectInputStream(new FileInputStream("auctionPlayers.txt"))) {
                players = (ArrayList<Player>) fileIn.readObject();
            } catch (FileNotFoundException e) {
                System.out.println("No file found. Please fetch data from the server first.");
            } catch (Exception e) {
                System.err.println("Error reading players from file: " + e.getMessage());
            }

            if (players.isEmpty()) {
                System.out.println("No players found.");
                return;
            }

            ObservableList<Player> playerList = FXCollections.observableArrayList(players);
            listView.setItems(playerList);

            listView.setCellFactory(listView -> new ListCell<>() {
                private final Button buyButton = new Button("Buy");

                @Override
                protected void updateItem(Player player, boolean empty) {
                    super.updateItem(player, empty);
                    if (empty || player == null) {
                        setText(null);
                        setGraphic(null);
                    } else {
                        setText(String.format(
                                "Name: %s | Position: %s | Age: %d | Jersey Number: %d",
                                player.getName(), player.getPosition(), player.getAge(), player.getJerseyNumber()
                        ));
                        buyButton.setOnAction(event -> {
                            BuyFunction(player, playerList); // Pass the list and player to the function
                        });
                        setGraphic(buyButton);
                    }
                }
            });
        });

        fetchPlayersTask.setOnFailed(event -> {
            Throwable e = fetchPlayersTask.getException();
            System.err.println("Error fetching players: " + e.getMessage());
        });

        new Thread(fetchPlayersTask).start();
        System.out.println("Current working directory: " + System.getProperty("user.dir"));
    }










    private void BuyFunction(Player p,ObservableList<Player> playerList) {
        System.out.println("Buying player: " + p.getName());
       Player newPlayer= new Player(p.getName(),p.getCountry(),p.getAge(),p.getHeight(),clubName,p.getPosition(),p.getJerseyNumber(),p.weeklySalary);
       //collection.deletePlayer(p);
       collection.addPlayer(newPlayer);
       playerList.remove(p);

       try (ObjectOutputStream fileOut=new ObjectOutputStream(new FileOutputStream("auctionPlayers.txt"))){
           ArrayList<Player> updatedPlayers = new ArrayList<>(playerList);
           fileOut.writeObject(updatedPlayers);
       }catch (Exception e){
           System.out.println("can not update file :"+e.getMessage());
       }
    }
}
