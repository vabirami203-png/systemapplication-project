/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project;

import java.sql.Date;
import javafx.event.ActionEvent;



/**
 *
 * @author abira
 */
public class Bilvoicepoojo {
    private  String name;
    private  long phone;
    private  String mail;
    private Date evedate;
    private String event;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public Date getEvedate() {
        return evedate;
    }

    public void setEvedate(Date evedate) {
        this.evedate = evedate;
    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public Bilvoicepoojo(String name, long phone, String mail, Date evedate, String event) {
        this.name = name;
        this.phone = phone;
        this.mail = mail;
        this.evedate = evedate;
        this.event = event;
    }

    public Bilvoicepoojo() {
    }

    void getName(String name) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void getPhone(long pho) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void getMail(String mail) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void getEvent(ActionEvent event) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    void getEvedate(Date dt) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
            
}
