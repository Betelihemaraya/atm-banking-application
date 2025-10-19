
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class Deposit extends JFrame implements ActionListener{
    JButton deposit,back;
    JTextField amount;
    String pinnumber;
    Deposit(String pinnumber){
        this. pinnumber=pinnumber;
         setLayout(null);
        ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2=il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,700,700);
        add(image);
        
        JLabel text=new JLabel("Enter the amount,you want to deposit");
        text.setBounds(177,190,400,20);
         text.setForeground(Color.white);
         text.setFont(new Font("Raleway",Font.BOLD,11));
        image.add(text);
        
         amount=new JTextField();
        amount.setBounds(200,250,173,20);
        amount.setFont(new Font("Raleway",Font.BOLD,11));
        image.add(amount);
        
       deposit=new JButton("Deposit");
       deposit.setBounds(280,310,80,20);
       deposit.addActionListener(this);
       image.add(deposit);
       
       back=new JButton("Back");
       back.setBounds(280,350,80,20);
       back.addActionListener(this);
       image.add(back);
        
         getContentPane().setBackground(Color.white);
       // setUndecorated(true);
        setBounds(300,30,700,700);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==deposit){
            String number=amount.getText();
            Date date=new Date();
            if(number.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter the amount,you want to deposit");
            }else{
                try{
                Conn conn=new Conn();
                String query="insert into bank values('"+pinnumber+"','"+date+"','Deposit','"+number+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"BR "+number+" deposited successfully");
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
                }catch(Exception e){
                    System.out.println(e);
                }
            }
        }else if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }
    public static void main(String[] args){
       new Deposit("");
    }
}
