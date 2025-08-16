package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AddEcoInfluencerController {

    @FXML
    private TableColumn<AddInfluencer, String> addressColumn;

    @FXML
    private TextField addressTextfield;

    @FXML
    private TableColumn<AddInfluencer, Integer> mobileNumberColumn;

    @FXML
    private TextField mobileTextField;

    @FXML
    private TableColumn<AddInfluencer, String> nameColumn;

    @FXML
    private TextField nameTextfield;

    @FXML
    private TableColumn<AddInfluencer, String> platfromColumn;

    @FXML
    private ComboBox<String> platfromCombobox;

    @FXML
    private TableView<AddInfluencer> tableview;

    @javafx.fxml.FXML
    public void initialize() {
        platfromCombobox.getItems().addAll("YouTube","Instagram","Blog","TikTok");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        platfromColumn.setCellValueFactory(new PropertyValueFactory<>("platform"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        mobileNumberColumn.setCellValueFactory(new PropertyValueFactory<>("mobile"));

    }

    @FXML
    void addinfluencerButton(ActionEvent event) {
        tableview.getItems().clear();
        String name=nameTextfield.getText();
        int mobile=Integer.parseInt(mobileTextField.getText());
        String address=addressTextfield.getText();
        String platform=platfromCombobox.getValue();
        String email= null;
        File f= null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try{
            f=new File("Addinfluencer.bin");
            if(f.exists()){
                fos=new FileOutputStream(f,true);
                oos=new AppendableObjectOutPutStream(fos);
            }
            else{
                fos=new FileOutputStream(f);
                oos=new ObjectOutputStream(fos);
            }
            AddInfluencer y=new AddInfluencer(email,name,mobile,address,platform);
            tableview.getItems().add(y);

            oos.writeObject(y);

        }catch(IOException ex){
            Logger.getLogger(AddEcoInfluencerController.class.getName()).log(Level.SEVERE, null, ex);
        }finally{
            try {
                if(oos!=null){
                    oos.close();
                }
            }catch(IOException ex){
                Logger.getLogger(AddEcoInfluencerController.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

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
    void showAllinfluencer(ActionEvent event) {
        tableview.getItems().clear();
        loadAll();

    }
    public void loadAll() {
        ObjectInputStream ois = null;
        try {
            AddInfluencer y;
            ois = new ObjectInputStream(new FileInputStream("Addinfluencer.bin"));
            while (true) {
                y = (AddInfluencer) ois.readObject();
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
