package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SalesManagerDashboardController {

    @FXML
    void MarketingLeadButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/marketingLeads.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Marketing Lead");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void bookingRequestbutton(ActionEvent event) {

    }

    @FXML
    void customerInquriesbutton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/customerInquiries.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Customer Inquires");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void guestButton(ActionEvent event) {

    }

    @FXML
    void guestmanagebutton(ActionEvent event) {

    }

    @FXML
    void manageguestbookingButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/manageGuestBookings.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Manage Booking");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void viewsalesButton(ActionEvent event) {

    }

    @FXML
    public void bookingplatfromButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/bookingplatform.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Booking Platform");
        window.setScene(scene2);
        window.show();
    }
}
