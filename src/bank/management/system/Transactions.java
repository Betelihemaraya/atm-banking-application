
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Transactions extends JFrame implements ActionListener{
    JButton deposit,withdraw,cash,ministatement,pinchange,balance,exit;
    String pinnumber;
    Transactions(String pinnumber){
        this.pinnumber=pinnumber;
          setLayout(null);
        
        ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2=il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text=new JLabel("please select your Transactions");
        text.setBounds(180,190,500,20);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway",Font.BOLD,15));
       image. add(text);
       
        deposit=new JButton("Deposit");
       deposit.setBounds(200,230,80,20);
       deposit.addActionListener(this);
       image.add(deposit);
       
         withdraw=new JButton("Withdraw");
       withdraw.setBounds(280,230,93,20);
       withdraw.addActionListener(this);
       image.add(withdraw);
       
           cash=new JButton("Cash");
       cash.setBounds(200,270,80,20);
       cash.addActionListener(this);
       image.add(cash);
       
           ministatement=new JButton("M_State");
       ministatement.setBounds(280,270,93,20);
       ministatement.addActionListener(this);
       image.add(ministatement);
       
        pinchange=new JButton("P_change");
       pinchange.setBounds(200,310,89,20);
       pinchange.addActionListener(this);
       image.add(pinchange);
       
        balance=new JButton("Balance");
       balance.setBounds(280,310,93,20);
       balance.addActionListener(this);
       image.add(balance); 
         exit=new JButton("Exit");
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
          System.exit(0);
      } else if(ae.getSource()==deposit) {
          setVisible(false);
          new Deposit(pinnumber).setVisible(true);    
      }else if(ae.getSource()==withdraw)
      {
          setVisible(false);
          new Withdraw(pinnumber).setVisible(true); 
      }else if(ae.getSource()==cash){
        setVisible(false);
          new Cash(pinnumber).setVisible(true);   
      }else if(ae.getSource()==pinchange){
          setVisible(false);
          new PinChange(pinnumber).setVisible(true); 
      }else if(ae.getSource()==balance){
          setVisible(false);
          new BalanceEnquiry(pinnumber).setVisible(true); 
      }else if(ae.getSource()==ministatement){
        //  setVisible(false);
          new MiniStatement(pinnumber).setVisible(true); 
      }
    }
   public static void main(String[] args){
      new  Transactions("");
   } 
}
