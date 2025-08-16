module com.example.simulating_operations_of_an_eco_resort {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;


    opens com.example.simulating_operations_of_an_eco_resort to javafx.fxml;
    exports com.example.simulating_operations_of_an_eco_resort;
    opens com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager to javafx.fxml;
    exports com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;
    opens com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager to javafx.fxml;
    exports com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;
    opens com.example.simulating_operations_of_an_eco_resort.Login to javafx.fxml;
    exports com.example.simulating_operations_of_an_eco_resort.Login;

}