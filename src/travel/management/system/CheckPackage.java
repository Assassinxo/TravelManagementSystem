
package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;


public class CheckPackage extends JFrame  {
    
    CheckPackage(){
        
        setBounds(450,200,900,600);
        //setLayout(null);
        
        String[] package1 = new String[]{"package1.jpg","BRONZE PACKAGE","6 days and 7 Nights", "Airport Assistance at Aiport", "Half Day City Tour", "Welcome drinks on Arrival", "Daily Buffet", "Full Day 3 Island Cruise", "English Speaking Guide", "BOOK NOW", "Summer Special", "Rs 12000 only"};
      String[] package2 = new String[]{"package2.jpg","SILVER PACKAGE","4 days and 3 Nights", "Toll Free and Entrance Free Tickets", "Meet and Greet at Aiport", "Welcome drinks on Arrival", "Night Safari", "Full Day 3 Island Cruise", "Cruise with Dinner", "BOOK NOW", "Winter Special", "Rs 25000 only"};
      String[] package3 = new String[]{"package3.jpg","GOLD PACKAGE","6 days and 5 Nights", "Return Airfare", "Free Clubbing, Horse Riding & other Games", "Welcome drinks on Arrival", "Daily Buffet", "Stay in 5 Star Hotel", "BBQ Dinner", "BOOK NOW", "Winter Special", "Rs 32000 only"};
        getContentPane().setBackground(Color.white);
        
        JTabbedPane tab = new JTabbedPane();
        
        
        
        JPanel p1 = createPackage(package1);
        tab.addTab("Package 1",null,p1);
        //add(tab);
        
        JPanel p2 = createPackage(package2);
        tab.addTab("Package 2",null,p2);
        //add(tab);
        
        JPanel p3 = createPackage(package3);
        tab.addTab("Package 3",null,p3);
        add(tab);
        
        
        setVisible(true);
        
    }
    
    public JPanel createPackage(String[] pack){
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.white);
        
        JLabel l1 = new JLabel(pack[1]);
        l1.setBounds(50,5,300,30);
        l1.setFont(new Font("Tahoma", Font.BOLD,30));
        l1.setForeground(Color.yellow);
        p1.add(l1);
        
        JLabel l2 = new JLabel(pack[2]);
        l2.setBounds(30,60,300,30);
        l2.setFont(new Font("Tahoma", Font.BOLD,20));
        l2.setForeground(Color.red);
        p1.add(l2);
        
        JLabel l3 = new JLabel(pack[3]);
        l3.setBounds(30,110,300,30);
        l3.setFont(new Font("Tahoma", Font.BOLD,20));
        l3.setForeground(Color.blue);
        p1.add(l3);
        
        JLabel l4 = new JLabel(pack[4]);
        l4.setBounds(30,160,300,30);
        l4.setFont(new Font("Tahoma", Font.BOLD,20));
        l4.setForeground(Color.green);
        p1.add(l4);
        
        JLabel l5 = new JLabel(pack[5]);
        l5.setBounds(30,210,300,30);
        l5.setFont(new Font("Tahoma", Font.BOLD,20));
        l5.setForeground(Color.gray);
        p1.add(l5);
        
        JLabel l6 = new JLabel(pack[6]);
        l6.setBounds(30,260,300,30);
        l6.setFont(new Font("Tahoma", Font.BOLD,20));
        l6.setForeground(Color.red);
        p1.add(l6);
        
        JLabel l8 = new JLabel(pack[7]);
        l8.setBounds(30,310,300,30);
        l8.setFont(new Font("Tahoma", Font.BOLD,20));
        l8.setForeground(Color.blue);
        p1.add(l8);
        
        JLabel l7 = new JLabel(pack[8]);
        l7.setBounds(30,360,300,30);
        l7.setFont(new Font("Tahoma", Font.BOLD,20));
        l7.setForeground(Color.green);
        p1.add(l7);
        
        JLabel l9 = new JLabel(pack[9]);
        l9.setBounds(60,430,300,30);
        l9.setFont(new Font("Tahoma", Font.BOLD,25));
        l9.setForeground(Color.black);
        p1.add(l9);
        
        JLabel l10 = new JLabel(pack[10]);
        l10.setBounds(80,480,300,30);
        l10.setFont(new Font("Tahoma", Font.BOLD,25));
        l10.setForeground(Color.magenta);
        p1.add(l10);
        
        JLabel l11 = new JLabel(pack[11]);
        l11.setBounds(500,480,300,30);
        l11.setFont(new Font("Tahoma", Font.BOLD,25));
        l11.setForeground(Color.cyan);
        p1.add(l11);
        
        
        String im = "icons/"+pack[0];
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource(im));
        Image i2 = i1.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel lbl1 = new JLabel(i3);
        lbl1.setBounds(350,20,500,300);
        p1.add(lbl1);
        
        return p1;
    
    }
    
    public static void main(String[] args){
        new CheckPackage();
    
    }
    
}
