package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager.AppendableObjectOutPutStream;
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

public class CustomerInquiriesController {

    @FXML
    private TableColumn<customersinquries, Integer> contactColumn;

    @FXML
    private TextField contactTextField;

    @FXML
    private TextField guestNameTextField;

    @FXML
    private TableColumn<customersinquries, String> nameColumn;

    @FXML
    private TableView<customersinquries> tableView;

    @FXML
    private TableColumn<customersinquries, LocalDate> timeAnddateColumn;

    @FXML
    private DatePicker timedatePicker;

    @FXML
    private TableColumn<customersinquries, String> typeColumn;

    @FXML
    private ComboBox<String> typeOfCombobox;
    @javafx.fxml.FXML
    public void initialize() {
        typeOfCombobox.getItems().addAll("Booking","Tour Info","Pricing","Custom Requests");
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        timeAnddateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>("number"));

    }

    @FXML
    void backButton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/salesManagerDashboard.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Sales Manager Dasboard");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void showAllReport(ActionEvent event) {
        tableView.getItems().clear();
        loadAll();

    }

    @FXML
    void showallButton(ActionEvent event) {
        tableView.getItems().clear();
        String name=guestNameTextField.getText();
        int number=Integer.parseInt(contactTextField.getText());
        String type=typeOfCombobox.getValue();
        LocalDate date=timedatePicker.getValue();

        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("CustomersInquries.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            customersinquries y=new customersinquries(name,number,date,type);
            tableView.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(CustomerInquiriesController.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(CustomerInquiriesController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }


    }

    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            customersinquries y;
            ois = new ObjectInputStream(new FileInputStream("CustomersInquries.bin"));
            while (true) {
                y = (customersinquries) ois.readObject();
                tableView.getItems().add(y);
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
