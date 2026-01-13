
package travel.management.system;
import javax.swing.*;
import java.awt.*;
//import javax. swing.border.*;
import java.awt.event.*;


public class SignUp extends JFrame implements ActionListener {
    
    JTextField userNTF, nameTF, passTF, answerTF;
    Choice securityC;
    JButton create, back;
    
    
    SignUp(){
        
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JPanel p1 = new JPanel();
        p1.setBounds(0,0,500,400);
        p1.setBackground(new Color(133,193,233));
        p1.setLayout(null);
        add(p1);
        
        JLabel userN = new JLabel("Username:");
        userN.setFont(new Font("Raleway",Font.PLAIN,14));
        userN.setBounds(50,20, 125, 25);
        p1.add(userN);
        
        userNTF = new JTextField();
        userNTF.setBorder(BorderFactory.createEmptyBorder());
        userNTF.setFont(new Font("Raleway",Font.PLAIN,16));
        userNTF.setBounds(190,20,180,25);
        p1.add(userNTF);
        
        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Raleway",Font.PLAIN,14));
        name.setBounds(50,60, 125, 25);
        p1.add(name);
        
        nameTF = new JTextField();
        nameTF.setBorder(BorderFactory.createEmptyBorder());
        nameTF.setFont(new Font("Raleway",Font.PLAIN,16));
        nameTF.setBounds(190,60,180,25);
        p1.add(nameTF);
        
        JLabel pass = new JLabel("Password:");
        pass.setFont(new Font("Raleway",Font.PLAIN,14));
        pass.setBounds(50,100, 125, 25);
        p1.add(pass);
        
        passTF = new JTextField();
        passTF.setBorder(BorderFactory.createEmptyBorder());
        passTF.setFont(new Font("Raleway",Font.PLAIN,16));
        passTF.setBounds(190,100,180,25);
        p1.add(passTF);
        
        
        JLabel securityQ = new JLabel("Security Questions:");
        securityQ.setFont(new Font("Raleway",Font.PLAIN,14));
        securityQ.setBounds(50,140, 125, 25);
        p1.add(securityQ);
        
        securityC = new Choice();
        securityC.add("favourite character from The Boys");
        securityC.add("favourite character from Marvel");
        securityC.add("favourite character from DC");
        securityC.add("favourite character from One Piece");
        securityC.setBounds(190,140,210,25);
        p1.add(securityC);
        
        JLabel answer = new JLabel("Answer:");
        answer.setFont(new Font("Raleway",Font.PLAIN,14));
        answer.setBounds(50,180, 125, 25);
        p1.add(answer);
        
        answerTF = new JTextField();
        answerTF.setBorder(BorderFactory.createEmptyBorder());
        answerTF.setFont(new Font("Raleway",Font.PLAIN,16));
        answerTF.setBounds(190,180,180,25);
        p1.add(answerTF);
        
        create = new JButton("Create");
        create.setForeground(new Color(133,193,233));
        create.setBackground(Color.white);
        create.setBorder(BorderFactory.createEmptyBorder());
        create.addActionListener(this);
        create.setBounds(80,250,100,30);
        p1.add(create);
        
        back = new JButton("Back");
        back.setForeground(new Color(133,193,233));
        back.setBackground(Color.white);
        back.setBorder(BorderFactory.createEmptyBorder());
        back.addActionListener(this);
        back.setBounds(200,250,100,30);
        p1.add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup.png"));
        Image i2 = i1.getImage().getScaledInstance(250,250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel image = new JLabel(i3);
        image.setBounds(580,50, 250, 260);
        add(image);
        
        
        
       
        
        
        
        setBounds(350,200,900,360);
        //setLocation();
        setVisible(true);
        
        
        
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()==back){
            setVisible(false);
            new Login().setVisible(true);
        }
        
        else if(ae.getSource()==create){
            String uname = userNTF.getText();
            String nname = nameTF.getText();
            String pword =passTF.getText();
            String sq = securityC.getSelectedItem();
            String ans = answerTF.getText();
            
            Conn conn = new Conn();
            String query = "insert into account values('"+uname+"', '"+nname+"','"+pword+"','"+sq+"','"+ans+"')";
            
            try{
                
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Account created successfully");
                new Login().setVisible(true);
                
            
            
            }catch(Exception e){e.printStackTrace();}
            
        }
    
    }
    
    public static void main(String[] args){
        new SignUp();
    
    }
    
}
