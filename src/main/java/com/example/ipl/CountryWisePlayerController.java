package com.example.ipl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountryWisePlayerController {

    public Button backButton;
    @FXML
    private PieChart pieChart;
    @FXML
    private Label countryPlayerCount;
    @FXML
    private ListView<String> playerListView;

    public Scene previousScene;
    public Stage stage;

    private Collection collection; // Reference to the Collection class

    // Method to set the collection instance
    public void setCollection(Collection collection) {
        this.collection = collection;

        // Load and display data
        loadCountryWisePlayers();
    }

    // Method to populate the PieChart with data from collection.CountryWisePlayers()
    private void loadCountryWisePlayers() {
        if (collection == null) {
            System.err.println("Collection is not set in CountryWisePlayerController.");
            return;
        }

        // Fetch the HashMap of country-wise player counts
        HashMap<String, Integer> countryWiseData = (HashMap<String, Integer>) collection.CountryWisePlayers();

        // Convert HashMap entries to PieChart.Data
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
        for (Map.Entry<String, Integer> entry : countryWiseData.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }

        // Set the data in the PieChart
        pieChart.setData(pieChartData);
        pieChart.setTitle("Country-wise Player Distribution");

        // Add click listener to each slice of the PieChart
        for (PieChart.Data data : pieChartData) {
            data.getNode().setOnMouseClicked(event -> showPlayersForCountry(data.getName()));
        }
    }

    // Method to show players for the selected country
    private void showPlayersForCountry(String country) {
        if (collection == null) {
            System.err.println("Collection is not set in CountryWisePlayerController.");
            return;
        }

        // Fetch the list of players for the selected country
        ArrayList<Player> players = collection.searchByClubAndCountry(country,"any");

        // Update the ListView with the player names
        playerListView.setItems(FXCollections.observableArrayList());

        // Update the Label with the country name and player count
        countryPlayerCount.setText(String.format("%s: %d players", country, players.size()));
    }

    public void setPreviousScene(Scene currentScene) {
        this.previousScene = currentScene;
    }

    public void setStage(Stage currentStage) {
        this.stage = currentStage;
    }

    public  void BackMenu(){
        Stage stage1= (Stage) backButton.getScene().getWindow();
        stage1.setScene(previousScene);

    }
}
