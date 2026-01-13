
package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class DeleteDetails extends JFrame implements ActionListener{
    JButton delete;
    String uname;
    
    JLabel image,image1,username, usernameF, id, idF,numberF, number, name, nameF,
            gender, genderF, country, countryF, address, addressF, phone, phoneF, email, emailF;
    
    
    
    DeleteDetails(String uname){
        this.uname=uname;
        setLayout(null);
        getContentPane().setBackground(Color.white);
        setBounds(450,180,870,625);
        
        username = new JLabel("Username");
        username.setBounds(30,50,150,25);
        add(username);
        //username.setFont();
        
        usernameF = new JLabel();
        usernameF.setBounds(220,50,150,25);
        add(usernameF);
        
        id = new JLabel("Id");
        id.setBounds(30,110,150,25);
        add(id);
        
        idF = new JLabel();
        idF.setBounds(220,110,150,25);
        add(idF);
        
        number = new JLabel("Number");
        number.setBounds(30,170,150,25);
        add(number);
        
        numberF = new JLabel();
        numberF.setBounds(220,170,150,25);
        add(numberF);
        
        name = new JLabel("Name");
        name.setBounds(30,230,150,25);
        add(name);
        
        nameF = new JLabel();
        nameF.setBounds(220,230,150,25);
        add(nameF);
        
        gender = new JLabel("Gender");
        gender.setBounds(30,290,150,25);
        add(gender);
        
        genderF = new JLabel();
        genderF.setBounds(220,290,150,25);
        add(genderF);
        
        country = new JLabel("Country");
        country.setBounds(500,50,150,25);
        add(country);
        
        countryF = new JLabel();
        countryF.setBounds(690,50,150,25);
        add(countryF);
        
        address = new JLabel("Address");
        address.setBounds(500,110,150,25);
        add(address);
        
        addressF = new JLabel();
        addressF.setBounds(690,110,150,25);
        add(addressF);
        
        phone = new JLabel("Phone");
        phone.setBounds(500,170,150,25);
        add(phone);
        
        phoneF = new JLabel();
        phoneF.setBounds(690,170,150,25);
        add(phoneF);
        
        email = new JLabel("Phone");
        email.setBounds(500,230,150,25);
        add(email);
        
        emailF = new JLabel();
        emailF.setBounds(690,230,150,25);
        add(emailF);
        
        delete = new JButton("Delete");
        delete.setBackground(Color.black);
        delete.setForeground(Color.white);
        delete.setBounds(350, 350, 100, 25);
        delete.addActionListener(this);
        add(delete);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/viewall.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        image = new JLabel(i3);
        image.setBounds(10,400,600,200);
        add(image);
        
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/viewall.jpg"));
        Image i5 = i4.getImage().getScaledInstance(600, 200, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        image1 = new JLabel(i6);
        image1.setBounds(600,400,600,200);
        add(image1);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer where username ='"+uname+"'");
            
            while(rs.next()){
                
             usernameF.setText(rs.getString("username"));
             
             idF.setText(rs.getString("id"));
             numberF.setText(rs.getString("number"));
             nameF.setText(rs.getString("name"));
             genderF.setText(rs.getString("gender"));
             countryF.setText(rs.getString("country"));
             addressF.setText(rs.getString("address"));       
             phoneF.setText(rs.getString("phone"));
             emailF.setText(rs.getString("email"));        
                
                
                
            
            }
        
        
        
        }catch(Exception e){e.printStackTrace();}
                
        
        
        
        
        setVisible(true);
    
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==delete){
            try{
                Conn c = new Conn();
                c.s.executeUpdate("delete from account where username ='"+uname+"'");
                c.s.executeUpdate("delete from customer where username ='"+uname+"'");
                c.s.executeUpdate("delete from bookhotel where username ='"+uname+"'");
                c.s.executeUpdate("delete from bookpackage where username ='"+uname+"'");
                
                JOptionPane.showMessageDialog(null,"Data deleted successfully");
                setVisible(false);
                
            
            
            }catch(Exception e){
                e.printStackTrace();
            
            }
            //setVisible(false);
            
        
        }
    }
    
    public static void main(String[] args){
    new DeleteDetails("");
}
    
    

  
    
}
