
package travel.management.system;
import javax.swing.*;
import java.awt.*;
//import javax. swing.border.*;
import java.awt.event.*;
import java.sql.*;


public class ForgotPassword extends JFrame implements ActionListener {
    
       JTextField userNTF, nameTF,secQTF, passTF, answerTF;
        
        JButton search, retrieve, back;
    
        
        ForgotPassword(){
            
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JPanel p1 = new JPanel();
        p1.setBounds(30,30,500,280);
        //p1.setBackground(new Color(133,193,233));
        p1.setLayout(null);
        add(p1);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/forgotpassword.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(580,70, 200, 200);
        add(image);
        
        JLabel userN = new JLabel("Username:");
        userN.setFont(new Font("Raleway",Font.PLAIN,14));
        userN.setBounds(40,20, 100, 25);
        p1.add(userN);
        
        userNTF = new JTextField();
        userNTF.setBorder(BorderFactory.createEmptyBorder());
        userNTF.setFont(new Font("Raleway",Font.PLAIN,16));
        userNTF.setBounds(220,20,150,25);
        p1.add(userNTF);
        
        search = new JButton("Search");
        search.setBackground(Color.gray);
        search.setForeground(Color.white);
        search.setBorder(BorderFactory.createEmptyBorder());
        search.addActionListener(this);
        search.setBounds(380,20,100,25);
        p1.add(search);
        
        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Raleway",Font.PLAIN,14));
        name.setBounds(40,60, 100, 25);
        p1.add(name);
        
        nameTF = new JTextField();
        nameTF.setBorder(BorderFactory.createEmptyBorder());
        nameTF.setFont(new Font("Raleway",Font.PLAIN,16));
        nameTF.setBounds(220,60,150,25);
        p1.add(nameTF);
        
        JLabel secQ = new JLabel("Your Security Question:");
        secQ.setFont(new Font("Raleway",Font.PLAIN,14));
        secQ.setBounds(40,100, 180, 25);
        p1.add(secQ);
        
        secQTF = new JTextField();
        secQTF.setBorder(BorderFactory.createEmptyBorder());
        secQTF.setFont(new Font("Raleway",Font.PLAIN,16));
        secQTF.setBounds(220,100,270,25);
        p1.add(secQTF);
        
        JLabel ans = new JLabel("Answer:");
        ans.setFont(new Font("Raleway",Font.PLAIN,14));
        ans.setBounds(40,140, 180, 25);
        p1.add(ans);
        
        answerTF = new JTextField();
        answerTF.setBorder(BorderFactory.createEmptyBorder());
        answerTF.setFont(new Font("Raleway",Font.PLAIN,16));
        answerTF.setBounds(220,140,150,25);
        p1.add(answerTF);
        
        retrieve = new JButton("Retrieve");
        retrieve.setBackground(Color.gray);
        retrieve.setForeground(Color.white);
        retrieve.setBorder(BorderFactory.createEmptyBorder());
        retrieve.addActionListener(this);
        retrieve.setBounds(380,140,100,25);
        p1.add(retrieve);
        
        JLabel pass = new JLabel("Password:");
        pass.setFont(new Font("Raleway",Font.PLAIN,14));
        pass.setBounds(40,180, 180, 25);
        p1.add(pass);
        
        passTF = new JTextField();
        passTF.setBorder(BorderFactory.createEmptyBorder());
        passTF.setFont(new Font("Raleway",Font.PLAIN,16));
        passTF.setBounds(220,180,150,25);
        p1.add(passTF);
        
        back = new JButton("Back");
        back.setBackground(Color.gray);
        back.setForeground(Color.white);
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        back.setBounds(150,220,100,25);
        p1.add(back);
        
        
        
        setBounds(350,200,850,380);
        //setLocation();
        setVisible(true);
        
        
        }
        
       @Override
        public void actionPerformed(ActionEvent ae){
            String uname = userNTF.getText();
            Conn conn = new Conn();
            
            
            if(ae.getSource()==back){
                setVisible(false);
                new Login().setVisible(true);
                
            
            }
            
            else if(ae.getSource()==search){
                
                
                try{
                    ResultSet rs = conn.s.executeQuery("select * from account where username='"+uname+"'");
                    
                    while(rs.next()){
                        nameTF.setText(rs.getString("name"));
                        secQTF.setText(rs.getString("security"));
                        
                        
                    
                    }
                
                }catch(Exception e){e.printStackTrace();}
                
                
                
            
            }
            
            else if(ae.getSource()==retrieve){
                
                try{
                    ResultSet rs = conn.s.executeQuery("select * from account where username='"+uname+"'");
                    
                    while(rs.next()){
                        if(answerTF.getText().equals(rs.getString("answer"))){
                            passTF.setText(rs.getString("password"));
                        
                        }
                        else{
                            JOptionPane.showMessageDialog(null, "Incorrect answer");
                        
                        }
                        
                        
                        
                    
                    }
                
                }catch(Exception e){e.printStackTrace();}
                
                
            
            }
        
        }
        
        public static void main(String[] args){
        new ForgotPassword();
    
    }
    
}
