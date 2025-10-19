
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.*;

public class Withdraw extends JFrame implements ActionListener {
    JButton withdraw, back;
    JTextField amount;
    String pinnumber;

    Withdraw(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);
        ImageIcon il = new ImageIcon(ClassLoader.getSystemResource("icon/R.png"));
        Image i2 = il.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 700, 700);
        add(image);

        JLabel text = new JLabel("Enter the amount,you want to withdraw");
        text.setBounds(177, 190, 400, 20);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway", Font.BOLD, 11));
        image.add(text);

        amount = new JTextField();
        amount.setBounds(200, 250, 173, 20);
        amount.setFont(new Font("Raleway", Font.BOLD, 11));
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(280, 310, 90, 20);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(280, 350, 80, 20);
        back.addActionListener(this);
        image.add(back);

        getContentPane().setBackground(Color.white);
        // setUndecorated(true);
        setBounds(300, 30, 700, 700);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please Enter the amount,you want to withdraw");
            } else {
                try {
                    Conn conn = new Conn();
                    ResultSet rs = conn.s.executeQuery("select * from bank where pin='" + pinnumber + "'");
                    int balance = 0;
                    while (rs.next()) {
                        if (rs.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(rs.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }
                    if(balance < Integer.parseInt(amount.getText())){
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                        return;
                    }
                    String query = "insert into bank values('" + pinnumber + "','" + date + "','Withdraw','" + number
                            + "')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "BR " + number + " Withdraw successfully");
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdraw("");
    }
}
