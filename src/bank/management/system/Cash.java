
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
public class Cash extends JFrame implements ActionListener{
    JButton deposit,withdraw,cash,ministatement,pinchange,balance,exit;
    String pinnumber;
    Cash(String pinnumber){
        this.pinnumber=pinnumber;
          setLayout(null);
        
        ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2=il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text=new JLabel("Select Withdraw Amaount");
        text.setBounds(180,190,500,20);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway",Font.BOLD,15));
       image. add(text);
       
        deposit=new JButton("BR 100");
       deposit.setBounds(200,230,80,20);
       deposit.addActionListener(this);
       image.add(deposit);
       
         withdraw=new JButton("BR 500");
       withdraw.setBounds(280,230,93,20);
       withdraw.addActionListener(this);
       image.add(withdraw);
       
           cash=new JButton("BR 1000");
       cash.setBounds(200,270,80,20);
       cash.addActionListener(this);
       image.add(cash);
       
           ministatement=new JButton("BR 2000");
       ministatement.setBounds(280,270,93,20);
       ministatement.addActionListener(this);
       image.add(ministatement);
       
        pinchange=new JButton("BR 5000");
       pinchange.setBounds(200,310,89,20);
       pinchange.addActionListener(this);
       image.add(pinchange);
       
        balance=new JButton("Rs 10000");
       balance.setBounds(280,310,93,20);
       balance.addActionListener(this);
       image.add(balance); 
         exit=new JButton("Back");
       exit.setBounds(200,350,89,20);
       exit.addActionListener(this);
       image.add(exit);
       
        
        getContentPane().setBackground(Color.white);
        setUndecorated(true);
        setBounds(300,30,700,700);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
      if(ae.getSource()==exit){
          //System.exit(0);
          setVisible(false);
          new Transactions(pinnumber).setVisible(true);
      } else  {
       String amount=((JButton)ae.getSource()).getText().substring(3);//br 500 
       Conn c=new Conn();
       try{
           
           ResultSet rs=c.s.executeQuery("select * from bank where pin='"+ pinnumber+"'");
           int balance=0;
           while(rs.next()){
               if(rs.getString("type").equals("Deposit")){
                   balance += Integer.parseInt(rs.getString("amount"));  
               }else{
                  balance -= Integer.parseInt(rs.getString("amount"));  
               }
           }
           if(ae.getSource() !=exit && balance < Integer.parseInt(amount)){
               JOptionPane.showMessageDialog(null, "Insufficient Balance");
               return;
           }
           Date date=new Date();
           String query="insert into bank value('"+pinnumber+"','"+date+"','Withdraw','"+amount+"')";
           c.s.executeUpdate(query);
              JOptionPane.showMessageDialog(null,"Br "+ amount +" debited successfully");
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
       }catch(Exception e){
           System.out.println(e);
       }
      }
    }
   public static void main(String[] args){
      new  Cash("");
   } 
}
