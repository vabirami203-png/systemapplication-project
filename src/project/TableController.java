/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author abira
 */
public class TableController implements Initializable {

    @FXML
    private TableView<Dao> tbview;
    @FXML
    private TableColumn<Dao, Integer> sno;
    @FXML
    private TableColumn<Dao, String> services;
    @FXML
    private Label labst1;
    @FXML
    private Label labst3;
    @FXML
    private Label labst2;
    @FXML
    private Label labbook;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb){
        
        Wedcatalog obj=new Wedcatalog();
        
        try {
            ArrayList list=obj.Selectwed();
            ObservableList<Dao>tablelist=FXCollections.observableArrayList();
                
              tablelist.addAll(list);
              
              tbview.setItems(tablelist);
              sno.setCellValueFactory(new PropertyValueFactory<>("id") );
              services.setCellValueFactory(new PropertyValueFactory<>("name"));
              
            
            
        } catch (Exception ex) {
            Logger.getLogger(TableController.class.getName()).log(Level.SEVERE, null, ex);
        }
        
                
        
    }    

    @FXML
    private void clickbooking(MouseEvent event) throws IOException {
          
       Parent root = FXMLLoader.load(getClass().getResource("Bookpage.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
    }
    
}
