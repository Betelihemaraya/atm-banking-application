
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener{
    JButton signup,clear,login;
    JTextField cardTextField;
     JPasswordField pinTextField;
    Login(){
       
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
        ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icon/logo.jpg"));
        Image i2=il.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(70,10,100,100);
        add(image);
        
        JLabel text=new JLabel("Welcome to A.T.M");
        text.setBounds(200,20,400,40);
        text.setFont(new Font("osward",Font.BOLD,40));
        text.setForeground(Color.black);
        add(text);
        
         JLabel cardno=new JLabel("Card No:");
        cardno.setBounds(120,150,200,30);
        cardno.setFont(new Font("raleway",Font.BOLD,20));
       cardno.setForeground(Color.black);
        add(cardno);
        
         cardTextField=new JTextField();
        cardTextField.setBounds(220,150,230,30);
        cardTextField.setFont(new Font("arial",Font.BOLD,16));
        add(cardTextField);
        
         JLabel pin=new JLabel("PIN:");
        pin.setBounds(150,200,200,30);
       pin.setFont(new Font("serif",Font.BOLD,20));
        pin.setForeground(Color.black);
        add(pin);
        
         pinTextField=new  JPasswordField();
         pinTextField.setBounds(220,200,230,30);
         pinTextField.setFont(new Font("arial",Font.BOLD,16));
        add(pinTextField);
        
         login=new JButton("SIGN IN");
        login.setBounds(220,250,100,30);
        login.setBackground(Color.black);
         login.setForeground(Color.white);
         login.addActionListener(this);
        add(login);
        
          clear=new JButton("CLEAR");
        clear.setBounds(350,250,100,30);
        clear.setBackground(Color.black);
         clear.setForeground(Color.white);
          clear.addActionListener(this);
        add(clear);
        
          signup=new JButton("SIGN UP");
        signup.setBounds(220,320,230,30);
        signup.setBackground(Color.black);
         signup.setForeground(Color.white);
          signup.addActionListener(this);
        add(signup);
        
        getContentPane().setBackground(Color.white);
        
        
         setBounds(100,100,900,500);
       
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==clear){
            pinTextField.setText("");
           cardTextField.setText("");
        }else if(ae.getSource()==login){
            Conn conn=new Conn();
            String cardnumber=cardTextField.getText();
            String pinnumber=pinTextField.getText();
            String query="select *from login where cardnumber='"+cardnumber+"' and pinnumber='"+pinnumber+"'";
           // conn.s.executeUpdate(query);
           try{
            ResultSet rs= conn.s.executeQuery(query); 
            if(rs.next()){
                setVisible(false);
                new Transactions(pinnumber).setVisible(true);
            }else{
                JOptionPane.showMessageDialog(null, "Incorrect card number or pin number");
            }
           }catch(Exception e){
               System.out.println(e);
           }
        }else if(ae.getSource()==signup){
          setVisible(true) ; 
          new SignupOne().setVisible(true);
        }
    }
    public static void main(String[] args){
        new Login();
        
    }
}
