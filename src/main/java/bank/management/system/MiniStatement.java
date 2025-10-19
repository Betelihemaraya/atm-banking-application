
package bank.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
public class MiniStatement extends JFrame {
     String pinnumber;
    MiniStatement( String pinnumber){
         this.pinnumber=pinnumber;
        setTitle("MINISTATEMENT");
        /**
         ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2=il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);**/
        
        setLayout(null);
        
        JLabel mini=new JLabel();
        mini.setBounds(20,70,400,200);
        add(mini);
        
         JLabel bank=new JLabel("Tigray National Bank");
        bank.setBounds(70,30,300,20);
       // bank.setForeground(Color.white);
       bank.setFont(new Font("Raleway",Font.BOLD,18));
        add(bank);
       
       JLabel balance=new JLabel();
        balance.setBounds(20,240,300,20);
        //card.setForeground(Color.white);
       // card.setFont(new Font("Raleway",Font.BOLD,15));
       add(balance);
       
         JLabel card=new JLabel();
        card.setBounds(20,80,300,20);
        //card.setForeground(Color.white);
       // card.setFont(new Font("Raleway",Font.BOLD,15));
       add(card);
           
       try{
          
            Conn conn=new Conn();
        ResultSet rs=  conn.s.executeQuery("select * from login where pinnumber='"+pinnumber+"'");//'"+pinnumber+"'"
        
        while(rs.next()){
            card.setText("Card Number:"+rs.getString("cardnumber").substring(0,4)+"XXXXXXXX"+rs.getString("cardnumber").substring(12));
        }
       }catch(Exception e){
           System.out.println(e);
       }
       try{
          
           Conn conn=new Conn();
             int bal=0;
        ResultSet rs=  conn.s.executeQuery("select * from bank where pin= '"+pinnumber+"'");//'7767'");
         while(rs.next()){
            mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
       if(rs.getString("type").equals("Deposit")){
                   bal += Integer.parseInt(rs.getString("amount"));  
               }else{
                  bal -= Integer.parseInt(rs.getString("amount"));  
               }
       }
       balance.setText("Your Current Balance is "+ bal);
       }catch(Exception e){
           System.out.println(e);
       }
     
        
           getContentPane().setBackground(Color.white);
        //setUndecorated(true);
        setBounds(20,30,400,600);
        setVisible(true);
        
    }
    public static void main(String[] args){
       new MiniStatement("");
    }
}
