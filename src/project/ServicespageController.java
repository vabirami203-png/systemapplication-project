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
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

/**
 * FXML Controller class
 *
 * @author abira
 */
public class ServicespageController implements Initializable {

    @FXML
    private Label labservices;
    @FXML
    private CheckBox wed;
    @FXML
    private CheckBox bday;
    @FXML
    private CheckBox off;
    @FXML
    private CheckBox clg;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void clickwedding(ActionEvent event) throws IOException {
        
          
       Parent root = FXMLLoader.load(getClass().getResource("Table.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
    }

    @FXML
    private void clickbday(ActionEvent event) throws IOException {
        
          
       Parent root = FXMLLoader.load(getClass().getResource("Bdaytable.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
    }

    @FXML
    private void clickoffice(ActionEvent event) {
    }

    @FXML
    private void clickclg(ActionEvent event) {
    }
    
}
