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

public class MarketingLeadsController {

    @FXML
    private TableColumn<MarketingLead, Integer> contactColumn;

    @FXML
    private TextField contactInfoTextField;

    @FXML
    private TableColumn<MarketingLead, LocalDate> dateColumn;

    @FXML
    private DatePicker datepicker;

    @FXML
    private TableColumn<MarketingLead, String> nameColumn;

    @FXML
    private TextField nameTextField;

    @FXML
    private TableColumn<MarketingLead, String> sourceColumn;

    @FXML
    private ComboBox<String> sourceCombobobx;

    @FXML
    private TableView<MarketingLead> tableview;

    @javafx.fxml.FXML
    public void initialize() {
        sourceCombobobx.getItems().addAll("campaign","ad", "influencer");
        sourceColumn.setCellValueFactory(new PropertyValueFactory<>("source"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
    }

    @FXML
    void addNarketingButton(ActionEvent event) {
        tableview.getItems().clear();
        String name=nameTextField.getText();
        int contacNumber=Integer.parseInt(contactInfoTextField.getText());
        String source=sourceCombobobx.getValue();
        LocalDate date=datepicker.getValue();

        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("MarketingLead.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            MarketingLead y=new MarketingLead(name,contacNumber,source,date);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(MarketingLeadsController.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(MarketingLeadsController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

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
    void showAllButton(ActionEvent event) {
        tableview.getItems().clear();
        loadAll();

    }

    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            MarketingLead y;
            ois = new ObjectInputStream(new FileInputStream("MarketingLead.bin"));
            while (true) {
                y = (MarketingLead) ois.readObject();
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
