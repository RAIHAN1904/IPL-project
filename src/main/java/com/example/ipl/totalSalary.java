package com.example.ipl;

import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class totalSalary {
    public Button backButton;
    public Label totalSalary;
    public Collection collection;
    public Scene previousScene;
    public TextField searchButton;

    public void backMenue(ActionEvent event) {
        Stage stage= (Stage) backButton.getScene().getWindow();
         stage.setScene(previousScene);
    }
    public void setPreviousScene(Scene s){
        this.previousScene=s;
    }

    public void TotalSalary(){
        String clubName=searchButton.getText();
        if (clubName.isEmpty()) {
            showAlert("Input Error", "Club name cannot be empty. Please enter a club name.");
            return;
        }

        // Check if club exists
        if (!collection.isExistThisClub(clubName)) {
            showAlert("Search Error", "No club found with the name \"" + clubName + "\".");
            return;
        }
        long salary=collection.totalSalaryOfClub(clubName);
        totalSalary.setText("Total Salary : "+salary);

    }

    private void showAlert(String searchError, String s) {
        Alert alert=new Alert(Alert.AlertType.WARNING);
        alert.setTitle(searchError);
        alert.setHeaderText(null);
        alert.setContentText(s);
        alert.showAndWait();
    }


    public void setCollection(Collection collection) {
        this.collection=collection;
    }

    public void EraseFunction(ActionEvent event) {
        searchButton.clear();
        totalSalary.setText("Total Salary");
    }
}
