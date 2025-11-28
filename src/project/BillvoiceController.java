/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project;

import static com.sun.org.apache.xalan.internal.lib.ExsltDatetime.date;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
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
public class BillvoiceController implements Initializable {
    
    @FXML
    private TextField custname;
    @FXML
    private TextField evename;
    @FXML
    private TextField evedate;
    @FXML
    private TextField custmail;
    @FXML
    private Label Cancel;
    @FXML
    private Label confrom;

    /**
     * Initializes the controller class.
     */
   
    
  
    @FXML
    private TextField cusphone;
    @FXML
    private Button up1;
    @FXML
    private Button up2;
    @FXML
    private Button up3;
    @FXML
    private Button up4;
    @FXML
    private Button up5;
    
    
     
   

    @Override
    public void initialize(URL location, ResourceBundle resources) {

      BillvoiceController vc=new BillvoiceController();
      String na1=  BookpageController.name;
    
        Wedcatalog ob=new Wedcatalog();
        try {
          Bilvoicepoojo an  =ob.select1(na1);
            String cn=an.getName();
            long ph=an.getPhone();
              String pho=  Long.toString(ph);
          String mil=  an.getMail();
          String eve=an.getEvent();
          Date dt=an.getEvedate();
            System.out.println(cn);
            System.out.println(dt);
            String date = dt.toString();
          
            custname.setText(cn);
          cusphone.setText(pho);
          custmail.setText(mil);
          evename.setText(eve);
          evedate.setText(date);
          
        } catch (Exception ex) {
            Logger.getLogger(BillvoiceController.class.getName()).log(Level.SEVERE, null, ex);
        }
     
        }   

    @FXML
    private void clickcancelk(MouseEvent event)throws Exception{
        
          Parent root = FXMLLoader.load(getClass().getResource("Bookpage.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
    }

    @FXML
    private void clickconfrom(MouseEvent event)throws Exception{
        
          Parent root = FXMLLoader.load(getClass().getResource("Lastpage.fxml"));
        
        Scene scene = new Scene(root);
        
        Project.stage1.setScene(scene);
        Project.stage1.show();
    }

    @FXML
    private void changename(ActionEvent event) throws Exception {
        
         Wedcatalog ob=new Wedcatalog();
      String n1=custname.getText();
      String ph=cusphone.getText();
     Long pho= Long.parseLong(ph);
     
        Bilvoicepoojo po =ob.updatename(n1, pho);
        String  cp=Long.toString(pho);
        
                custname.setText(n1);
        
        
    }

    @FXML
    private void changeph(ActionEvent event) throws Exception {
        
         Wedcatalog ob=new Wedcatalog();
      String n1=  BookpageController.name;
      String ph=cusphone.getText();
     Long pho= Long.parseLong(ph);
     
        Bilvoicepoojo po =ob.updatephone(n1, pho);
        String  cp=Long.toString(pho);
        
                cusphone.setText(cp);
        
    }

    @FXML
    private void changemail(ActionEvent event) throws Exception {
           Wedcatalog ob=new Wedcatalog();
      String n1=  BookpageController.name;
      String mil=custmail.getText();
     
        Bilvoicepoojo po =ob.updatemail(n1, mil);
        
                cusphone.setText(mil);
    }

    @FXML
    private void changeeva(ActionEvent event) throws Exception {
         Wedcatalog ob=new Wedcatalog();
      String n1=  BookpageController.name;
      String ena=evename.getText();
     
        Bilvoicepoojo po =ob.updatemail(n1, ena);
        
                cusphone.setText(ena);
    }

    @FXML
    private void changedt(ActionEvent event) throws Exception {
        
        Wedcatalog ob=new Wedcatalog();
      String n1=  BookpageController.name;
      String dat=evedate.getText();
        Date dt=Date.valueOf(dat);
        Bilvoicepoojo po =ob.updatevedat(n1, dt);
        String edat=dt.toString();
        
                cusphone.setText(edat);
    }

}
    

