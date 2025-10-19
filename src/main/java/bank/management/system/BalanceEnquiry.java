
package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
public class BalanceEnquiry  extends JFrame implements ActionListener{
    JButton back;
    String pinnumber;
    BalanceEnquiry(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
         ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2=il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        
          back=new JButton("BACK");
       back.setFont(new Font("Raleway",Font.BOLD,15));
        back.setBounds(270,350,112,20);
         back.addActionListener(this);
        image. add(back);
        
           Conn c=new Conn();
           int balance=0;
       try{
           
           ResultSet rs=c.s.executeQuery("select * from bank where pin='"+ pinnumber+"'");
           
           while(rs.next()){
               if(rs.getString("type").equals("Deposit")){
                   balance =balance + Integer.parseInt(rs.getString("amount"));  
               }else{
                  balance =balance - Integer.parseInt(rs.getString("amount"));  
               }
           }
       }catch(Exception e){
           System.out.println(e);
       }
       
         JLabel text=new JLabel("Your Current Balance is "+ balance);
        text.setBounds(180,190,300,20);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway",Font.BOLD,15));
       image. add(text);
       
           getContentPane().setBackground(Color.white);
        setUndecorated(true);
        setBounds(300,30,700,700);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
           new Transactions(pinnumber).setVisible(true);
           
         
    }
    public static void main(String[] args){
    new BalanceEnquiry("");
    }
}
