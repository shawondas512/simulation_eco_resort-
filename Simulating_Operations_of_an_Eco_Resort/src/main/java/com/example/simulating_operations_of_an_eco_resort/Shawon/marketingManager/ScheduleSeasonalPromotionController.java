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

public class ScheduleSeasonalPromotionController {

    @FXML
    private TableColumn<SeasonalPromotion, LocalDate> ebdDateColumn;

    @FXML
    private DatePicker enddatepicker;

    @FXML
    private TableColumn<SeasonalPromotion, String> promotionNameColumn;

    @FXML
    private ComboBox<String> promotionNamecombobox;

    @FXML
    private ComboBox<String> promotionTypeCombobox;

    @FXML
    private TableColumn<SeasonalPromotion, LocalDate> startDatecolumn;

    @FXML
    private DatePicker startDatepicker;

    @FXML
    private TableView<SeasonalPromotion> tableview;

    @FXML
    private TextField targetaudienceTextfield;

    @FXML
    private TableColumn<SeasonalPromotion, String> typecolumn;

    @javafx.fxml.FXML
    public void initialize() {
        promotionTypeCombobox.getItems().addAll("Discount", "Bundle", "Early","Access","Flash Sale");
        promotionNamecombobox.getItems().addAll("Eid Offer","Winter Sale","Summer sale");
        promotionNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ebdDateColumn.setCellValueFactory(new PropertyValueFactory<>("end"));
        startDatecolumn.setCellValueFactory(new PropertyValueFactory<>("start"));
        typecolumn.setCellValueFactory(new PropertyValueFactory<>("type"));
    }

    @FXML
    void addbutton(ActionEvent event) {
        tableview.getItems().clear();
        String name=promotionNamecombobox.getValue();
        String type=promotionTypeCombobox.getValue();
        String audience=targetaudienceTextfield.getText();
        LocalDate start=startDatepicker.getValue();
        LocalDate end=enddatepicker.getValue();
        String email= null;
        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("ScheduleSeasonalPromotion.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            SeasonalPromotion y=new SeasonalPromotion(email,name,type,audience,start,end);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(SeasonalPromotion.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(SeasonalPromotion.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }

    @FXML
    void bAckbutton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/marketingmanagerDashboard.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Dashboard");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void showallButton(ActionEvent event) {
        tableview.getItems().clear();
        loadAll();

    }

    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            SeasonalPromotion y;
            ois = new ObjectInputStream(new FileInputStream("ScheduleSeasonalPromotion.bin"));
            while (true) {
                y = (SeasonalPromotion) ois.readObject();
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
