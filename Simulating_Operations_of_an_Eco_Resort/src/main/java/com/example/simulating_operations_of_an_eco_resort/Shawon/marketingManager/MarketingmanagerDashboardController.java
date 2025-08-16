package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class MarketingmanagerDashboardController {

    @FXML
    void SeasonalPromotionButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/scheduleSeasonalPromotion.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Seasonal Promotion");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void addecoInfulencerbutton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/addEcoInfluencer.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Create New Camping");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void createnewcampingbutton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/createNewCampaign.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Create New Camping");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void ecotourpackageButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/ecoTourPackages.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Eco Tour Package");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void engagementHeatmapbutton(ActionEvent event) {

    }

    @FXML
    void generateMonthlyReportButton(ActionEvent event) {

    }

    @FXML
    void updateBrandingButton(ActionEvent event) {

    }

    @FXML
    void viewCampaignButton(ActionEvent event) {

    }

}
