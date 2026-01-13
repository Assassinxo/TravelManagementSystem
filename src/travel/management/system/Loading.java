
package travel.management.system;
import javax.swing.*;
import java.awt.*;


public class Loading extends JFrame implements Runnable {
    Thread t;
    JProgressBar bar;
    String uname;
    
    public void run(){
        
        try{
            
            for(int i=1;i<=101;i++){
                int max = bar.getMaximum();
                int val = bar.getValue();
                
                if(val<max){
                    bar.setValue(bar.getValue()+1);
                    
                
                }else{
                    setVisible(false);
                    new Dashboard(uname);
                    //
                
                
                }
                
                Thread.sleep(50);
            
            }
        
        
        }catch(Exception e){e.printStackTrace();}
        
    
    }
    
    
    
    
    
    Loading(String uname){
        
        this.uname=uname;
        setLayout(null);
        t = new Thread(this);
        
        
        
        JLabel text1 = new JLabel("Welcome to travel and tourism");
        text1.setFont(new Font("Raleway",Font.BOLD,35));
        text1.setForeground(Color.blue);
        text1.setBounds(50,20, 600, 40);
        add(text1);
        
        JLabel text2 = new JLabel("Loading, please wait");
        text2.setFont(new Font("Raleway",Font.PLAIN,16));
        text2.setForeground(Color.red);
        text2.setBounds(230,130,150,30);
        add(text2);
        
        JLabel text = new JLabel("Welcome "+ uname);
        text.setForeground(Color.red);
        text.setFont(new Font("Raleway",Font.PLAIN,16));
        text.setBounds(20,310, 400, 40);
        add(text);
        
        bar = new JProgressBar();
        bar.setBounds(150,100,300,35);
        bar.setStringPainted(true);
        add(bar);
        
        
        
        setBounds(500,200,650,400);
        setLocation(500,200);
        getContentPane().setBackground(Color.white);
        
        
        t.start();
        setVisible(true);
        
        
        
        
    
    }
    
    
    
    
    public static void main(String[] args){
        new Loading("");
    
    }
}
