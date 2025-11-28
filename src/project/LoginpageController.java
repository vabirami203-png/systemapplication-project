/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author abira
 */
public class LoginpageController implements Initializable {

    @FXML
    private Label welid;
    @FXML
    private Label ladname;
    @FXML
    private Label sloid;
    @FXML
    private Label labpass;
    @FXML
    private TextField txtname;
    @FXML
    private TextField txtpass;
    @FXML
    private Button login;
    @FXML
    private Button cancel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void clicklogin(ActionEvent event) throws IOException {
        String name=txtname.getText();
        String pass=txtpass.getText();
        if(name.equals("yalisai")){
            
            if(pass.equals("yal@23")){
            
                  
       Parent root = FXMLLoader.load(getClass().getResource("Servicespage.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
            }
            else{
            
            String wrs="wrongpass";
            txtpass.setText(wrs);
           
         }
      
        }
        else{
       showInfoAlert();

        }
        
        
    }
    public void cleardata(){
    txtname.clear();
    txtpass.clear();
    
    }

    @FXML
    private void clickcancel(ActionEvent event) {
        cleardata();
                
        
    }
    
    public void showInfoAlert() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText("This is an information alert");
        alert.setContentText("Wrong user!");
        alert.showAndWait();
    }
    
}
