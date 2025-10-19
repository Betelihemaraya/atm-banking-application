
package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class PinChange extends JFrame implements ActionListener{
    
    JPasswordField repin,pin;
    JButton change,back;
    String pinnumber;
    PinChange(String pinnumber)
    { this.pinnumber= pinnumber;
        setLayout(null);
        
        ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2=il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
         JLabel text=new JLabel("Change your Pin");
        text.setBounds(200,190,500,20);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway",Font.BOLD,15));
       image. add(text);
       
        JLabel pintext=new JLabel("NEW PIN:");
        pintext.setBounds(200,230,120,20);
        pintext.setForeground(Color.white);
        pintext.setFont(new Font("Raleway",Font.BOLD,15));
       image. add(pintext);
       
        pin=new JPasswordField();
        pin.setFont(new Font("Raleway",Font.BOLD,15));
        pin.setBounds(270,230,112,20);
        image. add(pin);
       
        JLabel reptext=new JLabel("Confirm:");
        reptext.setBounds(200,270,120,20);
        reptext.setForeground(Color.white);
        reptext.setFont(new Font("Raleway",Font.BOLD,15));
       image. add(reptext);
       
       repin=new JPasswordField();
        repin.setFont(new Font("Raleway",Font.BOLD,15));
        repin.setBounds(270,270,112,20);
        image. add(repin);
       
       change=new JButton("CHANGE");
       change.setFont(new Font("Raleway",Font.BOLD,15));
        change.setBounds(270,310,112,20);
        change.addActionListener(this);
        image. add(change);
        
         back=new JButton("BACK");
       back.setFont(new Font("Raleway",Font.BOLD,15));
        back.setBounds(270,350,112,20);
         back.addActionListener(this);
        image. add(back);
        
       getContentPane().setBackground(Color.white);
        setUndecorated(true);
        setBounds(300,30,700,700);
        setVisible(true);  
    }
    public void actionPerformed(ActionEvent ae){
       if(ae.getSource()==change){
        try{
            String npin=pin.getText();
            String rpin=repin.getText();
            if(!npin.equals(rpin)){
                 JOptionPane.showMessageDialog(null, "Enter your pin does not match");
                 return;
            }
           if(npin.equals("")){
                 JOptionPane.showMessageDialog(null, " please Enter new your pin ");
                 return;
            }
           if(rpin.equals("")){
                 JOptionPane.showMessageDialog(null, " please confirm your new pin ");
                 return;
            }
           Conn conn=new Conn();
           String query1="update bank  set pin ='"+rpin+"' where pin ='"+pinnumber+"'";
           String query2="update login  set pinnumber ='"+rpin+"' where pinnumber ='"+pinnumber+"'";
           String query3="update signupthree set pinnumber ='"+rpin+"' where pinnumber ='"+pinnumber+"'";
           conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
             conn.s.executeUpdate(query3);
              JOptionPane.showMessageDialog(null, " PIN CHANGED SUCCESSFULLY ");
               setVisible(false);
           new Transactions(rpin).setVisible(true);
        }catch(Exception e){
            System.out.println(e);
        }
      }else
       {
           setVisible(false);
           new Transactions(pinnumber).setVisible(true);
       }
    }
    public static void main(String[] args){
        new PinChange("").setVisible(true);
    }
}
