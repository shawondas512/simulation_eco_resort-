package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EcoTourPackagesController {

    @FXML
    private TableColumn<EcoTourPackage, String> avaibilabilityColumn;

    @FXML
    private TextField availabilityTextfield;

    @FXML
    private TableColumn<EcoTourPackage, LocalDate> durationColumn;

    @FXML
    private DatePicker durationCombobox;

    @FXML
    private TableColumn<EcoTourPackage, String> packageNAmeColumn;

    @FXML
    private ComboBox<String> packageNAmeCombobox;

    @FXML
    private TableColumn<EcoTourPackage, Integer> priceColumn;

    @FXML
    private TextField pricecomBobox;

    @FXML
    private TableView<EcoTourPackage> tableview;

    @javafx.fxml.FXML
    public void initialize() {
        packageNAmeCombobox.getItems().addAll("Adventure", "Cultural", "Nature");
        packageNAmeColumn.setCellValueFactory(new PropertyValueFactory<>("packageName"));
        durationColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        avaibilabilityColumn.setCellValueFactory(new PropertyValueFactory<>("avalibality"));


    }

    @FXML
    void allpackagebutton(ActionEvent event) {
        tableview.getItems().clear();
        loadAllData();

    }

    @FXML
    void backButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/marketingmanagerDashboard.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Dashboard");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void confirmButton(ActionEvent event) {
        tableview.getItems().clear();
        String packageNAme=packageNAmeCombobox.getValue();
        int price=Integer.parseInt(pricecomBobox.getText());
        LocalDate date=durationCombobox.getValue();
        String avalibility=availabilityTextfield.getText();
        String email= null;
        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("EcoTourPackage.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            EcoTourPackage y=new EcoTourPackage(email,packageNAme,price,date,avalibility);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(EcoTourPackagesController.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(EcoTourPackagesController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }
    public void loadAllData() {
        ObjectInputStream ois = null;
        try {
            EcoTourPackage y;
            ois = new ObjectInputStream(new FileInputStream("EcoTourPackage.bin"));
            while (true) {
                y = (EcoTourPackage) ois.readObject();
                tableview.getItems().add(y);
            }
        } catch (Exception ex) {
            try {
                if (ois != null) {
                    ois.close();
                }
            } catch (IOException ex2) {
                ex2.printStackTrace();
            }
            ex.printStackTrace();
        }
    }

}