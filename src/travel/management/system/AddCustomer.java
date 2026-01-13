
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
public class AddCustomer extends JFrame implements ActionListener {
    
    JLabel labelusername, nameTF;
    JRadioButton male,female;
    ButtonGroup genderBG;
    JComboBox comboid;
    JButton add, back;
    String username;
    JTextField numberTF, countryTF, addressTF, emailTF, phoneNTF;
    
    AddCustomer(String username){
        this.username=username;
        setBounds(450,200,850,550);
        setLayout(null);
        getContentPane().setBackground(Color.white);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 50, 150, 20);
        add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(220, 50, 150, 25);
        add(labelusername);
        
        JLabel lblid = new JLabel("Id");
        lblid.setBounds(30, 90, 150, 25);
        add(lblid);
        
        comboid = new JComboBox(new String[] {"Passport", "Aadhar Card", "Pan Card", "Ration Card"});
        comboid.setBounds(220,90,150,25);
        comboid.setBackground(Color.white);
        add(comboid);
        
        JLabel number = new JLabel("Number");
        number.setBounds(30, 130, 150, 25);
        add(number);
        
        numberTF = new JTextField();
        numberTF.setBounds(220,130,150,25);
        add(numberTF);
        
        JLabel name = new JLabel("Name");
        name.setBounds(30, 170, 150, 25);
        add(name);
        
        nameTF = new JLabel();
        nameTF.setBounds(220,170,150,25);
        add(nameTF);
        
        JLabel gender = new JLabel("Gender");
        gender.setBounds(30, 220, 150, 25);
        add(gender);
        
        male = new JRadioButton("Male");
        male.setBounds(220,220,70,25);
        male.setBackground(Color.white);
        add(male);
        
        female = new JRadioButton("Female");
        female.setBounds(300,220,70,25);
        female.setBackground(Color.white);
        add(female);
        
        genderBG = new ButtonGroup();
        genderBG.add(male);
        genderBG.add(female);
        
        JLabel country = new JLabel("Country");
        country.setBounds(30, 270, 150, 25);
        add(country);
        
        countryTF = new JTextField();
        countryTF.setBounds(220,270,150,25);
        add(countryTF);
        
        JLabel address = new JLabel("Address");
        address.setBounds(30, 320, 150, 25);
        add(address);
        
        addressTF = new JTextField();
        addressTF.setBounds(220,320,150,25);
        add(addressTF);
        
        JLabel email = new JLabel("Email");
        email.setBounds(30, 370, 150, 25);
        add(email);
        
        emailTF = new JTextField();
        emailTF.setBounds(220,370,150,25);
        add(emailTF);
        
        JLabel phoneN = new JLabel("Phone Number");
        phoneN.setBounds(30, 420, 150, 25);
        add(phoneN);
        
        phoneNTF = new JTextField();
        phoneNTF.setBounds(220,420,150,25);
        add(phoneNTF);
        
        add = new JButton("Add");
        add.setBounds(70,470,100,25);
        add.setBackground(Color.black);
        add.setForeground(Color.white);
        add.addActionListener(this);
        add(add);
        
        back = new JButton("Back");
        back.setBounds(220,470,100,25);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/newcustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400,500,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel lbl1 = new JLabel(i3);
        lbl1.setBounds(400,40,450,420);
        add(lbl1);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from account where username ='"+username+"'");
            while(rs.next()){
                nameTF.setText(rs.getString("name"));
                labelusername.setText(rs.getString("username"));
                
                
            
            }
        
        }catch(Exception e){e.printStackTrace();}
        
        
        
        
        
        
        
        
        
        
        
        
        
        setVisible(true);
        
    
    
    }
    
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()==add){
            
            String tuname,tid,tnumber,tname,tgender,tcountry,taddress,temail,tphonenum;
            
            tuname = username;
            tid = (String)comboid.getSelectedItem();
            tnumber = numberTF.getText();
            tname = nameTF.getText();
            tgender = null;
            if(male.isSelected())
                tgender = "Male";
            else{
                tgender = "Female";
            
            }
            tcountry = countryTF.getText();
            taddress = addressTF.getText();
            temail = emailTF.getText();
            tphonenum = phoneNTF.getText();
            
            
            try{
                Conn c = new Conn();
                String query = "insert into customer values('"+tuname+"', '"+tid+"','"+tnumber+"','"+tname+"','"+tgender+"','"+tcountry+"','"+taddress+"','"+tphonenum+"','"+temail+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Customer details added successfully"); 
                setVisible(false);
                
            
            }catch(Exception e){
                e.printStackTrace();
            
            }
            
                    
            
        
        }
        else if(ae.getSource()==back){
            setVisible(false);
            new Dashboard(username);
        
        }
    
    
    }
    
    
    
    public static void main(String[] args){
        new AddCustomer("");
    
    }
    
}
