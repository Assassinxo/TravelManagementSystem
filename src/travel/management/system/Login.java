
package travel.management.system;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class Login extends JFrame implements ActionListener {
    
    JButton login,signup,fpass;
    JTextField userNTF, passNTF;
    
    
    
    Login(){
        
        setLayout(null);
        
        JPanel panel =new JPanel();
        panel.setBounds(0,0,400,400);
        panel.setLayout(null);
        panel.setBackground(new Color(131,193,233));
        add(panel);
        
        JPanel panel1 =new JPanel();
        panel1.setBounds(400,0,400,400);
        panel1.setLayout(null);
        panel1.setBackground(Color.LIGHT_GRAY);
        add(panel1);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(100,120, 200, 200);
        panel.add(image);
        
        JLabel userN = new JLabel("Username");
        userN.setFont(new Font("Raleway",Font.PLAIN,20));
        userN.setBounds(60,20, 100, 25);
        panel1.add(userN);
        
        userNTF = new JTextField();
        userNTF.setBorder(BorderFactory.createEmptyBorder());
        userNTF.setFont(new Font("Raleway",Font.PLAIN,16));
        userNTF.setBounds(60,60,300,25);
        panel1.add(userNTF);
        
        JLabel password = new JLabel("Password");
        password.setFont(new Font("Raleway",Font.PLAIN,20));
        password.setBounds(60,110, 100, 25);
        panel1.add(password);
        
        passNTF = new JTextField();
        passNTF.setBorder(BorderFactory.createEmptyBorder());
        passNTF.setFont(new Font("Raleway",Font.PLAIN,16));
        passNTF.setBounds(60,150,300,25);
        panel1.add(passNTF);
        
        login = new JButton("Login");
        login.setBounds(60,200,130,30);
        login.setBackground(new Color(131,193,233));
        login.setForeground(Color.BLACK);
        login.setBorder(new LineBorder(new Color(131,193,233)));
        login.addActionListener(this);
        panel1.add(login);
        
        signup = new JButton("Sign Up");
        signup.setBounds(230,200,130,30);
        signup.setBackground(new Color(131,193,233));
        signup.setForeground(Color.BLACK);
        signup.setBorder(new LineBorder(new Color(131,193,233)));
        signup.addActionListener(this);
        panel1.add(signup);
        
        fpass = new JButton("Forgot Password");
        fpass.setBounds(140,250,130,30);
        fpass.setBackground(new Color(131,193,233));
        fpass.setForeground(Color.BLACK);
        fpass.setBorder(new LineBorder(new Color(131,193,233)));
        fpass.addActionListener(this);
        panel1.add(fpass);
        
        JLabel text = new JLabel("Trouble logging in...");
        text.setFont(new Font("Raleway",Font.PLAIN,10));
        text.setBounds(285,255, 100, 25);
        text.setForeground(Color.red);
        panel1.add(text);
        
        
        
                
        
        
        
        setSize(800,400);
        setLocation(350,200);
        getContentPane().setBackground(Color.WHITE);
        
        setVisible(true);
    
    
    
    
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==fpass){
            setVisible(false);
            new ForgotPassword();
        
        }
        
        else if(ae.getSource()==signup){
            setVisible(false);
            new SignUp();
        
        }
        
        else if(ae.getSource()==login){
            
            
            setVisible(false);
            String uname = userNTF.getText();
            String pword = passNTF.getText();
            
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from account where username = '"+uname+"' and password = '"+pword+"'");
                
                while(rs.next()){
                    
                    if(rs.getString("password").equals(pword) && rs.getString("username").equals(uname)){
                        setVisible(false);
                        new Loading(rs.getString("username"));
                
                     }
                    else{
                        JOptionPane.showMessageDialog(null, "Incorrect username or password" );
                    
                    }
                
                }
                
            
            }catch(Exception e){e.printStackTrace();}
        
        }
    
    }
    
    
    public static void main(String[] args){
        new Login();
    
    }
    
}
