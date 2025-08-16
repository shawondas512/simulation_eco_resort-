package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager.AppendableObjectOutPutStream;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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

public class BookingplatformController {

    @FXML
    private TableColumn<BokingPlatfrom, String> behaviorColumn;

    @FXML
    private TextField behaviorTextField;

    @FXML
    private TableColumn<BokingPlatfrom, String> bookColumn;

    @FXML
    private ComboBox<String> bookinhgTypeconbobox;

    @FXML
    private TableColumn<BokingPlatfrom, LocalDate> dateColumn;

    @FXML
    private DatePicker datepicker;

    @FXML
    private TableColumn<BokingPlatfrom, Integer> durationColumn;

    @FXML
    private TableView<BokingPlatfrom> tableview;

    @FXML
    private TextField visitdurationCmbobobx;

    @javafx.fxml.FXML
    public void initialize() {
        bookinhgTypeconbobox.getItems().addAll("Family","couple","solo tags");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        bookColumn.setCellValueFactory(new PropertyValueFactory<>("bookingType"));
        durationColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));
        behaviorColumn.setCellValueFactory(new PropertyValueFactory<>("pastBehaviour"));


    }

    @FXML
    void backbutton(ActionEvent event) throws IOException {
        Parent scene2Parent = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/simulating_operations_of_an_eco_resort/Shawon/salesManager/salesManagerDashboard.fxml")));
        Scene scene2 = new Scene(scene2Parent);
        Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
        window.setTitle("Sales Manager Dasboard");
        window.setScene(scene2);
        window.show();

    }

    @FXML
    public void showAllReportbutton(ActionEvent actionEvent) {
        tableview.getItems().clear();
        loadAll();

    }

    @FXML
    public void AllGuestButton(ActionEvent actionEvent) {
        tableview.getItems().clear();
        String guest=bookinhgTypeconbobox.getValue();
        int duration=Integer.parseInt(visitdurationCmbobobx.getText());
        LocalDate date=datepicker.getValue();
        String behavior=behaviorTextField.getText();
        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("BookingPlatfrom.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            BokingPlatfrom y=new BokingPlatfrom(guest,duration,behavior,date);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(BookingplatformController.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(BookingplatformController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }


    }


    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            BokingPlatfrom y;
            ois = new ObjectInputStream(new FileInputStream("BookingPlatfrom.bin"));
            while (true) {
                y = (BokingPlatfrom) ois.readObject();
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
