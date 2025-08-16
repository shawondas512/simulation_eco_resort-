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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CreateNewCampaignConroller {

    @FXML
    private ComboBox<String> campingCombobox;

    @FXML
    private TableColumn<CreateCamping, String> campingTypeColumn;

    @FXML
    private TableColumn<CreateCamping, LocalDate> endDatecolumn;

    @FXML
    private DatePicker endDatepicker;

    @FXML
    private ComboBox<String> mediaCombobox;

    @FXML
    private TableColumn<CreateCamping, String> platFormSectionColumn;

    @FXML
    private ComboBox<String> platfromCombobox;

    @FXML
    private TableColumn<CreateCamping, LocalDate> startDateColumn;

    @FXML
    private DatePicker startDatepicker;

    @FXML
    private TableView<CreateCamping> tableview;

    @FXML
    private ComboBox<String> targetCombobobx;


    @FXML
    public void initialize() {
        campingCombobox.getItems().addAll("Awareness","Ticket Sale","Merchandise","Promo","Sponsor Acknowledgement");
        mediaCombobox.getItems().addAll("Facebook","Instagram", "Twitter");
        platfromCombobox.getItems().addAll("Banner","Image","Video");
        targetCombobobx.getItems().addAll("Fans", "public","sponsors");
        campingTypeColumn.setCellValueFactory(new PropertyValueFactory<>("campingType"));
        startDateColumn.setCellValueFactory(new PropertyValueFactory<>("start"));
        platFormSectionColumn.setCellValueFactory(new PropertyValueFactory<>("platform"));
        endDatecolumn.setCellValueFactory(new PropertyValueFactory<>("end"));

    }

    @FXML
    void backbutton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/marketingManager/marketingmanagerDashboard.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Dashboard");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    void createCampingButton(ActionEvent event) {
        tableview.getItems().clear();
        String campingType=campingCombobox.getValue();
        LocalDate end=endDatepicker.getValue();
        String media=mediaCombobox.getValue();
        String platfrom=platfromCombobox.getValue();
        LocalDate start=startDatepicker.getValue();
        String target=targetCombobobx.getValue();
        String email= null;
        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("CreateCamping.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            CreateCamping y=new CreateCamping(email,campingType,start,target,end,platfrom,media);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(CreateNewCampaignConroller.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(CreateNewCampaignConroller.class.getName()).log(Level.SEVERE, null, ex);
            }
        }



    }

    @FXML
    void loadAllButton(ActionEvent event) {
        tableview.getItems().clear();
        loadAll();

    }
    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            CreateCamping y;
            ois = new ObjectInputStream(new FileInputStream("CreateCamping.bin"));
            while (true) {
                y = (CreateCamping) ois.readObject();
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
