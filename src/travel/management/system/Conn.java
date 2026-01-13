
package travel.management.system;
import java.sql.*;

public class Conn {
    
    //5 steps to connect
    Connection c;
    
    Statement s;
        
    
    
    
    
    Conn(){
        
        try{
            //step 1: register the driver class
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            //step 2: create a connection string
              //create an object of Connection interface Connection c in the class;
              //pass the value(concept=jdbc:database=mysql:// host=localhost: port=
                   //3306/database_name", "user", "pass") to getConnection() static method of DriverManager class
              
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/travelmanagementsystem", "root","root");
            
            //step 3: creating the statement. use Staetement s; class using connection class object c;
              //use createStatement() method;
            
            s=c.createStatement();
            
            //step 4: executing mysql queries
            
              
              
            

        }catch(Exception e){
    
          e.printStackTrace();

           }
    
    
    }
    
    
    
    
}
