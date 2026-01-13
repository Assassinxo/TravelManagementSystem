
package travel.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener{
    
    JButton addPersonalDetails, updatePersonalDetails, viewPersonalDetails,
            deletePersonalDetails, checkPackage, bookPackage, viewPackage,
            bookHotel,viewHotel, viewbookedHotel, destinations, payments, calculator, notepad, about;
    String uname;
    
    Dashboard(String uname){
        
        this.uname =uname;
        
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        //setBounds(0,0,1600,1000);
        //setLocation(0,0);
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0,0,102));
        p1.setBounds(0,0,1600,65);
        add(p1);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(70,70,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel lbl1 = new JLabel(i3);
        lbl1.setBounds(5,0,70,70);
        p1.add(lbl1);
        
        JLabel heading = new JLabel("Dashboard");
        heading.setBounds(80,10,300,40);
        heading.setForeground(Color.white);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        p1.add(heading);
        
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(0,65,300,900);
        p2.setBackground(new Color(0,0,102));
        add(p2);
        
        addPersonalDetails = new JButton("Add Personal Details");
        addPersonalDetails.setBounds(0,0,300,47);
        addPersonalDetails.setForeground(Color.white);
        addPersonalDetails.setBackground(new Color(0,0,102));
        addPersonalDetails.setFont(new Font("Tahoma",Font.BOLD,20));
        addPersonalDetails.addActionListener(this);
        //addPersonalDetails.setMargin(new Insets(0,0,0,60));
        p2.add(addPersonalDetails);
        
        updatePersonalDetails = new JButton("Update Personal Details");
        updatePersonalDetails.setBounds(0,47,300,47);
        updatePersonalDetails.setForeground(Color.white);
        updatePersonalDetails.setBackground(new Color(0,0,102));
        updatePersonalDetails.setFont(new Font("Tahoma",Font.BOLD,20));
        updatePersonalDetails.addActionListener(this);
        //updatePersonalDetails.setMargin(new Insets(0,0,0,130));
        p2.add(updatePersonalDetails);
        
        viewPersonalDetails = new JButton("View Personal Details");
        viewPersonalDetails.setBounds(0,94,300,47);
        viewPersonalDetails.setForeground(Color.white);
        viewPersonalDetails.setBackground(new Color(0,0,102));
        viewPersonalDetails.setFont(new Font("Tahoma",Font.BOLD,20));
        //viewPersonalDetails.setMargin(new Insets(0,0,0,130));
        viewPersonalDetails.addActionListener(this);
        
        p2.add(viewPersonalDetails);
        
        deletePersonalDetails = new JButton("Delete Personal Details");
        deletePersonalDetails.setBounds(0,141,300,47);
        deletePersonalDetails.setForeground(Color.white);
        deletePersonalDetails.setBackground(new Color(0,0,102));
        deletePersonalDetails.setFont(new Font("Tahoma",Font.BOLD,20));
        deletePersonalDetails.addActionListener(this);
        //deletePersonalDetails.setMargin(new Insets(0,0,0,130));
        p2.add(deletePersonalDetails);
        
        checkPackage = new JButton("Check Packages");
        checkPackage.setBounds(0,188,300,47);
        checkPackage.setForeground(Color.white);
        checkPackage.setBackground(new Color(0,0,102));
        checkPackage.setFont(new Font("Tahoma",Font.BOLD,20));
        checkPackage.addActionListener(this);
        //checkPackage.setMargin(new Insets(0,0,0,130));
        p2.add(checkPackage);
        
        bookPackage = new JButton("Book Package");
        bookPackage.setBounds(0,235,300,47);
        bookPackage.setForeground(Color.white);
        bookPackage.setBackground(new Color(0,0,102));
        bookPackage.setFont(new Font("Tahoma",Font.BOLD,20));
        bookPackage.addActionListener(this);
        //bookPackage.setMargin(new Insets(0,0,0,130));
        p2.add(bookPackage);
        
        viewPackage = new JButton("View Package");
        viewPackage.setBounds(0,282,300,47);
        viewPackage.setForeground(Color.white);
        viewPackage.setBackground(new Color(0,0,102));
        viewPackage.setFont(new Font("Tahoma",Font.BOLD,20));
        viewPackage.addActionListener(this);
        //viewPackage.setMargin(new Insets(0,0,0,130));
        p2.add(viewPackage);
        
                
        viewHotel = new JButton("View Hotels");
        viewHotel.setBounds(0,329,300,47);
        viewHotel.setForeground(Color.white);
        viewHotel.setBackground(new Color(0,0,102));
        viewHotel.setFont(new Font("Tahoma",Font.BOLD,20));
        viewHotel.addActionListener(this);
        //viewHotel.setMargin(new Insets(0,0,0,130));
        p2.add(viewHotel);
        
        bookHotel = new JButton("Book Hotels");
        bookHotel.setBounds(0,376,300,47);
        bookHotel.setForeground(Color.white);
        bookHotel.setBackground(new Color(0,0,102));
        bookHotel.setFont(new Font("Tahoma",Font.BOLD,20));
        bookHotel.addActionListener(this);
        //bookHotel.setMargin(new Insets(0,0,0,130));
        p2.add(bookHotel);
        
        viewbookedHotel = new JButton("View Booked Hotels");
        viewbookedHotel.setBounds(0,423,300,47);
        viewbookedHotel.setForeground(Color.white);
        viewbookedHotel.setBackground(new Color(0,0,102));
        viewbookedHotel.setFont(new Font("Tahoma",Font.BOLD,20));
        viewbookedHotel.addActionListener(this);
        
        //viewbookedHotel.setMargin(new Insets(0,0,0,130));
        p2.add(viewbookedHotel);
        
        destinations = new JButton("View Destinations");
        destinations.setBounds(0,470,300,47);
        destinations.setForeground(Color.white);
        destinations.setBackground(new Color(0,0,102));
        destinations.setFont(new Font("Tahoma",Font.BOLD,20));
        destinations.addActionListener(this);
        //destinations.setMargin(new Insets(0,0,0,130));
        p2.add(destinations);
        
        payments = new JButton("Payments");
        payments.setBounds(0,517,300,47);
        payments.setForeground(Color.white);
        payments.setBackground(new Color(0,0,102));
        payments.setFont(new Font("Tahoma",Font.BOLD,20));
        payments.addActionListener(this);
        //payments.setMargin(new Insets(0,0,0,130));
        p2.add(payments);
        
        calculator = new JButton("Calculator");
        calculator.setBounds(0,564,300,47);
        calculator.setForeground(Color.white);
        calculator.setBackground(new Color(0,0,102));
        calculator.setFont(new Font("Tahoma",Font.BOLD,20));
        calculator.addActionListener(this);
        //calculator.setMargin(new Insets(0,0,0,130));
        p2.add(calculator);
        
        notepad= new JButton("Notepad");
        notepad.setBounds(0,611,300,47);
        notepad.setForeground(Color.white);
        notepad.setBackground(new Color(0,0,102));
        notepad.setFont(new Font("Tahoma",Font.BOLD,20));
        notepad.addActionListener(this);
        //notepad.setMargin(new Insets(0,0,0,130));
        p2.add(notepad);
        
        about= new JButton("About");
        about.setBounds(0,658,300,47);
        about.setForeground(Color.white);
        about.setBackground(new Color(0,0,102));
        about.setFont(new Font("Tahoma",Font.BOLD,20));
        about.addActionListener(this);
        //about.setMargin(new Insets(0,0,0,130));
        p2.add(about);
        
        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image ii2 = ii1.getImage().getScaledInstance(1650, 1000, Image.SCALE_DEFAULT);
        ImageIcon ii3 = new ImageIcon(ii2);
        JLabel lbl2 = new JLabel(ii3);
        lbl2.setBounds(0,0,1650,1000);
        add(lbl2);
        
        JLabel text = new JLabel("Travel and Tourism System");
        text.setBounds(400,70,1000,70);
        text.setForeground(Color.white);
        text.setFont(new Font("Tahoma",Font.BOLD,55));
        lbl2.add(text);
        
        
        
        
        
        
        
        setVisible(true);
        
    
    
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== addPersonalDetails){
            setVisible(false);
            new AddCustomer(uname).setVisible(true);
        
        
        }else if(ae.getSource()==updatePersonalDetails){
            setVisible(true);
            new UpdateCustomer(uname);
        
        }else if(ae.getSource()==viewPersonalDetails){
            setVisible(false);
            new ViewCustomer(uname).setVisible(true);
        
        }else if(ae.getSource()==checkPackage){
            setVisible(false);
            new CheckPackage().setVisible(true);
        
        }
        
        else if(ae.getSource()==bookPackage){
            setVisible(false);
            new BookPackage(uname).setVisible(true);
        
        }else if(ae.getSource()==viewPackage){
            setVisible(false);
            new ViewPackage(uname).setVisible(true);
        
        }
        
        else if(ae.getSource()==viewHotel){
            setVisible(false);
            new ViewHotel().setVisible(true);
        
        }else if(ae.getSource()==bookHotel){
            setVisible(false);
            new BookHotel(uname).setVisible(true);
        
        }
        
        else if(ae.getSource()==viewbookedHotel){
            setVisible(false);
            new ViewBookedHotel(uname).setVisible(true);
        
        }else if(ae.getSource()==destinations){
            setVisible(false);
            new Destinations().setVisible(true);
        
        }
        
        else if(ae.getSource()==payments){
            setVisible(false);
            new Payments().setVisible(true);
        
        }
        else if(ae.getSource()==calculator){
            try{
                Runtime.getRuntime().exec("calc.exe");
            
            }catch(Exception e){e.printStackTrace();}
        
        }
        else if(ae.getSource()==notepad){
            try{
                Runtime.getRuntime().exec("notepad.exe");
            
            }catch(Exception e){e.printStackTrace();}
        
        }
        else if(ae.getSource()==about){
            setVisible(false);
            new About().setVisible(true);
        
        }
        
        else if(ae.getSource()==deletePersonalDetails){
            setVisible(false);
            new DeleteDetails(uname).setVisible(true);
        
        }
    
    }
    
    public static void main(String args[]){
        new Dashboard("");
    
    }
    
}
