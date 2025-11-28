/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author abira
 */
public class BookpageController implements Initializable {

    @FXML
    private Label booknow;
    @FXML
    private Label labname;
    @FXML
    private Label labphone;
    @FXML
    private Label labmail;
    @FXML
    private Label addres;
    @FXML
    private Label labdate;
    @FXML
    private Label labevent;
    @FXML
    private TextField txtaddress;
    @FXML
    private TextField txtevent;
    @FXML
    private TextField txtmail;
    @FXML
    private TextField txtdate;
    @FXML
    private TextField txtphone;
    @FXML
    private TextField txtname;
    @FXML
    private Button submit;
   public static String name; 
    @FXML
    private Label cancel;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    @FXML 
    private void clickx(MouseEvent event) throws Exception{
        
          System.out.println("insert sucessfully");
             Parent root = FXMLLoader.load(getClass().getResource("Servicespage.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
        
    }
    

    @FXML
    public Bilvoicepoojo clicksubmit(ActionEvent event) throws Exception {
          this.name = txtname.getText();
          
        String name=txtname.getText();
        String ph=txtphone.getText();
        long pho=Long.parseLong(ph);
        String mail=txtmail.getText();
         String events=txtevent.getText();
         String edate=txtdate.getText();
          Date dt=Date.valueOf(edate);
         String add=txtaddress.getText();

         Class.forName(Databaseproperties.driver);
         Connection con=DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name,Databaseproperties.user,Databaseproperties.pass_key);
         PreparedStatement ps=con.prepareStatement("insert into customerdetails values (?,?,?,?,?,?)");
        Bilvoicepoojo obj = new Bilvoicepoojo();
         ps.setString(1, name);
         ps.setLong(2, pho);
         ps.setString(3, mail);
         ps.setString(4, events);
         ps.setDate(5, dt);
         ps.setString(6,add);
         
       
         
         
        int num= ps.executeUpdate();
         if(num>0){
         
             System.out.println("insert sucessfully");
             Parent root = FXMLLoader.load(getClass().getResource("Confrim.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
         
         }
         else{
         
             System.out.println("not insert");
         }
              
       return obj;
    
    }

}
