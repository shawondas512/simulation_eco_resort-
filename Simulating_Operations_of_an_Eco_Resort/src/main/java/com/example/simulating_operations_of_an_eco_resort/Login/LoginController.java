package com.example.simulating_operations_of_an_eco_resort.Login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class LoginController {

    @FXML
    private TextField emailTextfield;

    @FXML
    private PasswordField passwordTextField;

    @FXML
    private ComboBox<String> ussrcombobobx;

    @javafx.fxml.FXML
    public void initialize() {
        ussrcombobobx.getItems().addAll("Marketing Manager","Sales Manager");

    }

    @FXML
    void createButton(ActionEvent event) {

    }

    @FXML
    void loginButton(ActionEvent event) throws IOException {
        String user = ussrcombobobx.getValue();

        if (user == null) {
            return; // nothing selected, just do nothing
        }
        if (user.equals("Marketing Manager")) {
            loadScene(event, "/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/marketingmanagerDashboard.fxml");
        } else if (user.equals("Sales Manager")) {
            loadScene(event, "/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/salesManagerDashboard.fxml");
        }

    }
    private void loadScene(ActionEvent event, String fxmlPath) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Dashboard");
        stage.show();
    }


}
