
package project;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class Wedcatalog {
    
public ArrayList Selectwed()throws Exception{

    Class.forName(Databaseproperties.driver);
    Connection con=  DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name,Databaseproperties.user, Databaseproperties.pass_key);
    PreparedStatement ps=  con.prepareStatement("Select * from catalog ");
    ResultSet rs=ps.executeQuery();
    
ArrayList list=new ArrayList();
   while (rs.next()){
    
    Dao obj=new Dao();
     int id= rs.getInt(1);
     String name=rs.getString(2);
     
     obj.setId(id);
     obj.setName(name);
     
    list.add(obj);
    
    
    }
    return list;

}

public ArrayList Selectbday()throws Exception{

    Class.forName(Databaseproperties.driver);
    Connection con=  DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name,Databaseproperties.user, Databaseproperties.pass_key);
    PreparedStatement ps=  con.prepareStatement("Select * from bdaycatalog ");
    ResultSet rs=ps.executeQuery();
    
ArrayList list=new ArrayList();
   while (rs.next()){
    
    Dao obj=new Dao();
     int id= rs.getInt(1);
     String name=rs.getString(2);
     
     obj.setId(id);
     obj.setName(name);
     
    list.add(obj);
    
    
    }
    return list;

}
public Bilvoicepoojo select1(String name)throws Exception{

       String na1=BookpageController.name;


               Class.forName(Databaseproperties.driver);
             Connection   con = DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name, Databaseproperties.user, Databaseproperties.pass_key);
        PreparedStatement ps= con.prepareStatement("select * from customerdetails where name=?");
       ps.setString(1,na1);
        ResultSet rs=  ps.executeQuery();
     Bilvoicepoojo obj=new Bilvoicepoojo();
     while(rs.next()){
             String cname= rs.getString(1);
             long cph=rs.getLong(2);
             String cmail=rs.getString(3);
       String ceve=rs.getString(4);
       Date edate=rs.getDate(5);
            
        obj.setName(cname);
        obj.setPhone(cph);
        obj.setMail(cmail);
        obj.setPhone(cph);
        obj.setEvent(ceve);
        obj.setEvedate(edate);
        
     }
  return obj;
}

public Bilvoicepoojo updatephone(String name,long phone)throws Exception{
  
    
    String na1=BookpageController.name;

   Class.forName(Databaseproperties.driver);
             Connection   con = DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name, Databaseproperties.user, Databaseproperties.pass_key);
        PreparedStatement ps= con.prepareStatement("update customerdetails set phone=? where name=?");
     Bilvoicepoojo op=new Bilvoicepoojo();
     
       ps.setLong(1, phone);
       ps.setString(2, na1);
       
       op.setName(na1);
       op.setPhone(phone);
        
        ps.executeUpdate();
        
        return op ;
   }
public Bilvoicepoojo updatename(String name,long phone)throws Exception{
  
    
    String na1=BookpageController.name;

   Class.forName(Databaseproperties.driver);
             Connection   con = DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name, Databaseproperties.user, Databaseproperties.pass_key);
        PreparedStatement ps= con.prepareStatement("update customerdetails set name=? where phone=?");
     Bilvoicepoojo op=new Bilvoicepoojo();
     
     ps.setString(1, na1);
       ps.setLong(2, phone);
      
       
       op.setName(na1);
       op.setPhone(phone);
        
        ps.executeUpdate();
        
        return op ;
   }
public Bilvoicepoojo updatemail(String name,String mail)throws Exception{
  
    
    String na1=BookpageController.name;

   Class.forName(Databaseproperties.driver);
             Connection   con = DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name, Databaseproperties.user, Databaseproperties.pass_key);
        PreparedStatement ps= con.prepareStatement("update customerdetails set mailid=? where name=?");
     Bilvoicepoojo op=new Bilvoicepoojo();
    
     ps.setString(1, mail);
     ps.setString(2, na1);
       
      
       
       op.setName(na1);
       op.setMail(mail);
        
        ps.executeUpdate();
        
        return op ;
   }

public Bilvoicepoojo updatevent(String name,String eventdt)throws Exception{
  
    
    String na1=BookpageController.name;

   Class.forName(Databaseproperties.driver);
             Connection   con = DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name, Databaseproperties.user, Databaseproperties.pass_key);
        PreparedStatement ps= con.prepareStatement("update customerdetails set bookingfor=? where name=?");
     Bilvoicepoojo op=new Bilvoicepoojo();
    
     ps.setString(1, eventdt);
     ps.setString(2, na1);
       
      
       
       op.setName(na1);
       op.setEvent(eventdt);
        
        ps.executeUpdate();
        
        return op ;
   }
public Bilvoicepoojo updatevedat(String name,Date dat)throws Exception{
  
    
    String na1=BookpageController.name;

   Class.forName(Databaseproperties.driver);
             Connection   con = DriverManager.getConnection(Databaseproperties.url+Databaseproperties.db_name, Databaseproperties.user, Databaseproperties.pass_key);
        PreparedStatement ps= con.prepareStatement("update customerdetails set date=? where name=?");
     Bilvoicepoojo op=new Bilvoicepoojo();
    
     ps.setDate(1, dat);
     ps.setString(2, na1);
       
      
       
       op.setName(na1);
       op.setEvedate(dat);
        
        ps.executeUpdate();
        
        return op ;


}




}