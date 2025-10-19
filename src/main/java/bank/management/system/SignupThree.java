
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
public class SignupThree extends JFrame implements ActionListener{
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit,cancel;
    String formno;
    SignupThree(String formno)
    {
        this.formno=formno;
        getContentPane().setBackground(Color.white);
     setLayout(null);
     JLabel l1=new JLabel("Page 3:Account Details"); 
    l1. setBounds(200,41,400,30);
    l1. setFont(new Font("Relaway",Font.BOLD,30));
    add(l1);
     
      JLabel type=new JLabel("Account Type:"); 
    type. setBounds(50,100,250,30);
    type. setFont(new Font("Relaway",Font.BOLD,23));
    add(type);
    
    r1=new JRadioButton("Saving Account:");
    r1.setFont(new Font("Raleway",Font.BOLD,17));
    r1.setBackground(Color.white);
    r1.setBounds(50,140,250,23);
   add(r1);
    
      r2=new JRadioButton("Fixed Deposit Account:");
    r2.setFont(new Font("Raleway",Font.BOLD,17));
    r2.setBackground(Color.white);
    r2.setBounds(50,180,250,23);
   add(r2);
   
      r3=new JRadioButton("Current Account:");
    r3.setFont(new Font("Raleway",Font.BOLD,17));
    r3.setBackground(Color.white);
    r3.setBounds(300,140,250,23);
   add(r3);
    
      r4=new JRadioButton("REcurring Deposit Account:");
    r4.setFont(new Font("Raleway",Font.BOLD,17));
    r4.setBackground(Color.white);
    r4.setBounds(300,180,250,23);
   add(r4);
   ButtonGroup s=new ButtonGroup();
   s.add(r1);
    s.add(r2);
     s.add(r3);
      s.add(r4);
      
         JLabel card=new JLabel("Card Number:"); 
    card. setBounds(50,220,250,30);
    card. setFont(new Font("Relaway",Font.BOLD,23));
    add(card);
    
    JLabel carddetail=new JLabel("your 16 card number "); 
    carddetail. setBounds(60,250,290,20);
    carddetail. setFont(new Font("Relaway",Font.BOLD,12));
    add(carddetail);
    
      JLabel number=new JLabel("XXXX-XXXX-XXXX-5824"); 
    number. setBounds(300,220,290,30);
    number. setFont(new Font("Relaway",Font.BOLD,23));
    add(number);
    
    
        JLabel pin=new JLabel("PIN:"); 
    pin. setBounds(50,280,250,30);
    pin. setFont(new Font("Relaway",Font.BOLD,23));
    add(pin);
    
     JLabel pindetail=new JLabel("your 4 digit password "); 
    pindetail. setBounds(50,310,290,20);
    pindetail. setFont(new Font("Relaway",Font.BOLD,12));
    add(pindetail);
    
      JLabel pnumber=new JLabel("XXXX"); 
    pnumber. setBounds(300,280,290,30);
    pnumber. setFont(new Font("Relaway",Font.BOLD,23));
    add(pnumber);
    
      JLabel services=new JLabel("Servicea Required:"); 
    services. setBounds(50,340,250,30);
    services. setFont(new Font("Relaway",Font.BOLD,20));
    add(services);
    
    c1=new JCheckBox("ATM Card");
    c1.setBackground(Color.white);
    c1.setFont(new Font("Raleway",Font.BOLD,16));
    c1.setBounds(50,370,250,18);
    add(c1);
     c2=new JCheckBox("Internet Banking");
    c2.setBackground(Color.white);
    c2.setFont(new Font("Raleway",Font.BOLD,16));
    c2.setBounds(300,370,250,18);
    add(c2);
     c3=new JCheckBox("Mobile Banking");
    c3.setBackground(Color.white);
    c3.setFont(new Font("Raleway",Font.BOLD,16));
    c3.setBounds(50,400,250,18);
    add(c3);
     c4=new JCheckBox("Email and SMS Alert");
    c4.setBackground(Color.white);
    c4.setFont(new Font("Raleway",Font.BOLD,16));
    c4.setBounds(300,400,250,18);
    add(c4);
     c5=new JCheckBox("Check Book");
    c5.setBackground(Color.white);
    c5.setFont(new Font("Raleway",Font.BOLD,16));
    c5.setBounds(50,430,250,18);
    add(c5);
     c6=new JCheckBox("E-Statment");
    c6.setBackground(Color.white);
    c6.setFont(new Font("Raleway",Font.BOLD,16));
    c6.setBounds(300,430,250,18);
    add(c6);
     c7=new JCheckBox("Hereby all the above  entered are correct ");
    c7.setBackground(Color.white);
    c7.setFont(new Font("Raleway",Font.BOLD,14));
    c7.setBounds(50,465,500,18);
    add(c7);
    
    submit=new JButton("Submit");
    submit.setForeground(Color.white);
    submit.setBackground(Color.black);
    submit.setBounds(70,500,100,20);
    submit.setFont(new Font("Raleway",Font.BOLD,14));
    submit.addActionListener(this);
    add(submit);
    
    cancel=new JButton("Cancel");
    cancel.setForeground(Color.white);
    cancel.setBackground(Color.black);
    cancel.setBounds(250,500,100,20);
    cancel.setFont(new Font("Raleway",Font.BOLD,14));
    cancel.addActionListener(this);
    add(cancel);
    
    setBounds(100,70,800,650);
    setVisible(true);
     
    }
    public void actionPerformed(ActionEvent ae){
    
     if(ae.getSource()==submit)
     {
      String accounttype=null;
      if(r1.isSelected()){
          accounttype=" Saving Account";
      }else if(r2.isSelected()){
          accounttype=" Fixed Deposit Account";
      }else if(r3.isSelected()){
          accounttype=" Current Account";
      }else if(r4.isSelected())
      {
         accounttype=" Recurring Deposit Account" ;
      }
      Random random=new Random();
      String cardnumber=""+Math.abs((random.nextLong()%90000000L)+5426897000000000L);
      
        String pinnumber=""+Math.abs((random.nextLong()%9000L)+1000L);
        
        String facility="";
        if(c1.isSelected()){
          facility=facility + " ATM CARD" ; 
        }else if(c2.isSelected()){
            facility=facility + " Internet Banking";
        }else if(c3.isSelected()){
            facility=facility + " Mobile Banking";
        }else if(c4.isSelected()){
            facility=facility + " Email and SMS Alert";
        }else if(c5.isSelected()){
            facility=facility + " Check Book";
        }else if(c6.isSelected()){
            facility=facility + " E-Statement";
        }
      
            try{
                if(accounttype.equals("")){
                    JOptionPane.showMessageDialog(null,"Account Type is Required");
                }else
                        {
                         Conn conn=new Conn();   
                         String query1="insert into signupthree values('"+ formno+"','"+ accounttype+"','"+ cardnumber+"','"+ pinnumber+"','"+ facility+"')";
                          String query2="insert into login values('"+ formno+"','"+ cardnumber+"','"+ pinnumber+"')";
                        conn.s.executeUpdate(query1);
                         conn.s.executeUpdate(query2);
                        JOptionPane.showMessageDialog(null, " Card Number:"+cardnumber+"\n Pin:"+pinnumber);
                        
                        setVisible(false);
                        new Deposit(pinnumber).setVisible(false);
                        }
            
        }catch(Exception e){
            System.out.println(e);
        }
        
     }else if(ae.getSource()==cancel)
     {
        setVisible(false);
        new Login().setVisible(true);
     }
    }
   public static void main(String[] args)  
   {
    new SignupThree("");   
   }
}
