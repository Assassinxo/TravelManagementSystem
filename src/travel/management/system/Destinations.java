
package travel.management.system;
import javax.swing.*;
import java.awt.*;


public class Destinations extends JFrame implements Runnable{
    
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10;
    
    JLabel[] l = new JLabel[]{l1,l2,l3,l4,l5,l6,l7,l8,l9,l10};
    Thread t;
    
    public void run(){
       // String[] text = new String[]{"JW Marriot","Mandarin Orientel","Four Seasons","Raddison Blue","Classio","The Bay Club","Breeze Blow","The Taj","Happy Morning","RiverView"};
        
        try{
            for(int i=0;i<=9;i++){
                
                l[i].setVisible(true);
                //caption.setText(text[i]);
                Thread.sleep(2000);
                l[i].setVisible(false);
            
            }
                
            
            
        
        }catch(Exception e){e.printStackTrace();}
    
    }
    
    Destinations(){
        setLayout(null);
        setBounds(500,200,800,600);
        getContentPane().setBackground(Color.white);
        t = new Thread(this);
       /* caption = new JLabel();
        caption.setBounds(50,500,1000,70);
        caption.setFont(new Font("Tahoma",Font.PLAIN,40));
        caption.setForeground(Color.white);
        add(caption); */
        
        
        ImageIcon i1=null,i2=null,i3=null,i4=null,i5=null,i6=null,i7=null,i8=null,i9=null,i10=null;
        ImageIcon[] im = new ImageIcon[]{i1,i2,i3,i4,i5,i6,i7,i8,i9,i10};
        
        Image j1=null,j2=null,j3=null,j4=null,j5=null,j6=null,j7=null,j8=null,j9=null,j10=null;
        Image[] jim = new Image[]{j1,j2,j3,j4,j5,j6,j7,j8,j9,j10};
        
        ImageIcon k1=null,k2=null,k3=null,k4=null,k5=null,k6=null,k7=null,k8=null,k9=null,k10=null;
        ImageIcon[] kim = new ImageIcon[]{k1,k2,k3,k4,k5,k6,k7,k8,k9,k10};
        
        
        for(int i=1;i<=10;i++){
            
        if(i==7) 
            im[i-1] = new ImageIcon(ClassLoader.getSystemResource("icons/dest"+i+".jpeg"));
        
        else if(i==2)
            im[i-1] = new ImageIcon(ClassLoader.getSystemResource("icons/dest"+i+".png"));
            
        else{   
        im[i-1] = new ImageIcon(ClassLoader.getSystemResource("icons/dest"+i+".jpg"));
        }
        jim [i-1] = im[i-1].getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        kim[i-1] = new ImageIcon(jim[i-1]);
        l[i-1] = new JLabel(kim[i-1]);
        l[i-1].setBounds(0,0,800,600);
        add(l[i-1]);
        
        
           
        
                
                
        
        }
        
        t = new Thread(this);
        t.start();
        
        
        setVisible(true);
        
        
        
        
        
    
    }
    
    public static void main(String[] args){
        new Destinations();
    
    }
    
}
