
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
//import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupTwo extends JFrame implements ActionListener{
  // long random;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    JComboBox category,education,occupation,income;
    String formno;
    SignupTwo(String formno){
        this.formno=formno;
        setTitle("NEW ACCOUNT APPLICATION FORM -PAGE  2");
          JLabel additionaldetails=new JLabel("Page 2:Additional Detaills");
        additionaldetails.setFont(new Font ("raleway",Font.BOLD,25));
        additionaldetails.setBounds(220,80,400,30);
        add(additionaldetails);
        
        
        String valCategary[]={"general","OBC","ST","SC","other"};
         JLabel fname=new JLabel("Category:");
        fname.setFont(new Font ("raleway",Font.BOLD,18));
        fname.setBounds(100,180,200,30);
        add(fname);
        
        
         category=new JComboBox(valCategary);
        // category.setFont(new Font ("raleway",Font.BOLD,18));
        category.setBounds(300,180,280,30);
         category.setBackground(Color.white);
        add(category);
         String valincome[]={"null","<150000","<250000","<5000000","upto 10000000"};
          JLabel dob=new JLabel("Income:");
        dob.setFont(new Font ("raleway",Font.BOLD,18));
        dob.setBounds(100,240,200,30);
        add(dob);
          income=new JComboBox(valincome);
        income.setBounds(300,240,280,30);
       // datechooser.setFont(new Font ("raleway",Font.PLAIN,18));
        income.setBackground( Color.white);
         add(income);
         
         String valeducation[]={"non-graduate","graduate","post graduate","doctrate","other"};
          JLabel gender=new JLabel("Edu-Qualification:");
        gender.setFont(new Font ("raleway",Font.BOLD,18));
        gender.setBounds(100,290,200,30);
        add(gender);
          education=new JComboBox(valeducation);
        education.setBounds(300,290,280,30);
       // datechooser.setFont(new Font ("raleway",Font.PLAIN,18));
        education.setBackground( Color.white);
         add(education);

         String valoccupation[]={"Cashier","shephered","bussiness","driver","other"};
          occupation=new JComboBox(valoccupation);
        occupation.setBounds(300,340,280,30);
       // datechooser.setFont(new Font ("raleway",Font.PLAIN,18));
        occupation.setBackground( Color.white);
         add(occupation);
        
         next=new JButton("Next");
        //next.setFont(new Font ("serif",Font.PLAIN,20));
        next.setBounds(700,600,100,40);
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.white);
        setLayout(null);
        setBounds(300,10,900,700);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
       // String formno=" "+random;
        String scategory=(String)category.getSelectedItem();
        String sincome=(String)income.getSelectedItem();
        String seducation=(String)education.getSelectedItem();
        String soccupation=(String)occupation.getSelectedItem();
        
        
        
          
          try{
              
                  Conn c=new Conn();
                  String query="insert into signuptwo (formno, category, income, educationr, occupation) values('"+formno+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"')";
              c.s.executeUpdate(query);
             //signuptwo object
              setVisible(false);
              new SignupThree(formno).setVisible(true);
          }catch(Exception e){
              System.out.println(e);
          }
    }
    public static void main(String[] args){
        new SignupTwo("");
    }
}
