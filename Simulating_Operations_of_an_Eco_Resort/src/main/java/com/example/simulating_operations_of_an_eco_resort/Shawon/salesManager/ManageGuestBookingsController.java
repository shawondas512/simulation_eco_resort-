package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager.AddEcoInfluencerController;
import com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager.AddInfluencer;
import com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager.AppendableObjectOutPutStream;
import com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager.CreateCamping;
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

public class ManageGuestBookingsController {

    @FXML
    private TextField guestNametetField;

    @FXML
    private TableColumn<ManageBooking, Integer> nameColumn;

    @FXML
    private TableColumn<ManageBooking, String> nameTablecolumn;

    @FXML
    private TextField numberOfguestField;

    @FXML
    private TextField numbertextField;

    @FXML
    private TableColumn<ManageBooking, String> paymentColumn;

    @FXML
    private ComboBox<String> paymentstatuscombobox;

    @FXML
    private DatePicker requestTextField;

    @FXML
    private TableColumn<ManageBooking, Integer> roomcolumn;

    @FXML
    private ComboBox<String> roomtypeCombobox;

    @FXML
    private TableView<ManageBooking> tableview;

    @javafx.fxml.FXML
    public void initialize() {
        roomtypeCombobox.getItems().addAll("Large","Small","Medium");
        paymentstatuscombobox.getItems().addAll("Cash","Card","Mobile Banking");
        nameTablecolumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
        paymentColumn.setCellValueFactory(new PropertyValueFactory<>("payment"));
        roomcolumn.setCellValueFactory(new PropertyValueFactory<>("numberOfGuest"));

    }

    @FXML
    void AllbookingButton(ActionEvent event) {
        tableview.getItems().clear();
        loadAll();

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
    void bookingButton(ActionEvent event) {
        tableview.getItems().clear();
        String name=guestNametetField.getText();
        int number=Integer.parseInt(numberOfguestField.getText());
        LocalDate date=requestTextField.getValue();
        int guestNo=Integer.parseInt(numbertextField.getText());
        String payment=paymentstatuscombobox.getValue();

        String email= null;
        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("ManageBooking.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            ManageBooking y=new ManageBooking(email,name,number,date,guestNo,payment);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(ManageGuestBookingsController.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(ManageGuestBookingsController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            ManageBooking y;
            ois = new ObjectInputStream(new FileInputStream("ManageBooking.bin"));
            while (true) {
                y = (ManageBooking) ois.readObject();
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
