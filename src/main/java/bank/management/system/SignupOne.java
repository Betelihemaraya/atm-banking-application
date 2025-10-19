
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupOne extends JFrame implements ActionListener{
    long random;
    JTextField nameTextField,pincodeTextField,fnameTextField,emailTextField,addressTextField,cityTextField,stateTextField;
    JButton next;
    JRadioButton male,female,married,unmarried,other;
    JDateChooser datechooser;
    
    SignupOne(){
        Random ran=new Random();
       random=Math.abs((ran.nextLong()%9000L) +1000L);
      // System.out.println(Math.abs((ran.nextLong()%9000L) +1000L));
        
        JLabel formno=new JLabel("APPLICATION FORM NO:"+random);
        formno.setFont(new Font ("raleway",Font.BOLD,38));
        formno.setBounds(140,20,600,40);
        add(formno);
        
          JLabel personaldetails=new JLabel("Page 1:Personal Detaills");
        personaldetails.setFont(new Font ("raleway",Font.BOLD,25));
        personaldetails.setBounds(220,80,400,30);
        add(personaldetails);
        
         JLabel name=new JLabel("Name:");
        name.setFont(new Font ("raleway",Font.BOLD,18));
        name.setBounds(100,140,200,30);
        add(name);
         nameTextField=new JTextField();
         nameTextField.setFont(new Font ("raleway",Font.BOLD,18));
        nameTextField.setBounds(300,140,280,30);
        add(nameTextField);
        
         JLabel fname=new JLabel("Father's Name:");
        fname.setFont(new Font ("raleway",Font.BOLD,18));
        fname.setBounds(100,180,200,30);
        add(fname);
         fnameTextField=new JTextField();
         fnameTextField.setFont(new Font ("raleway",Font.BOLD,18));
        fnameTextField.setBounds(300,180,280,30);
        add(fnameTextField);
        
          JLabel dob=new JLabel("Date Of Birth:");
        dob.setFont(new Font ("raleway",Font.BOLD,18));
        dob.setBounds(100,220,200,30);
        add(dob);
         datechooser=new JDateChooser();
        datechooser.setBounds(300,220,280,30);
        datechooser.setFont(new Font ("raleway",Font.PLAIN,18));
        datechooser.setForeground(new Color(105,105,105));
         add(datechooser);
        
          JLabel gender=new JLabel("GENDER:");
        gender.setFont(new Font ("raleway",Font.BOLD,18));
        gender.setBounds(100,260,200,30);
        add(gender);
        
         male=new JRadioButton("Male");
        male.setBackground(Color.white);
        male.setForeground(Color.black);
        male.setBounds(300,260,100,30);
        add(male);
       
         female=new JRadioButton("Female");
         female.setBackground(Color.white);
        female.setForeground(Color.black);
        female.setBounds(480,260,100,30);
        add(female);
        
        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(male);
         gendergroup.add(female);
         JLabel email=new JLabel("EMAIL ADDRESS:");
        email.setFont(new Font ("raleway",Font.BOLD,18));
        email.setBounds(100,300,200,30);
        add(email);
         emailTextField=new JTextField();
         emailTextField.setFont(new Font ("raleway",Font.BOLD,18));
        emailTextField.setBounds(300,300,280,30);
        add(emailTextField);
        
        JLabel marital=new JLabel("MARITAL STATUS:");
        marital.setFont(new Font ("raleway",Font.BOLD,18));
        marital.setBounds(100,340,200,30);
        add(marital);
        
          married=new JRadioButton("Married");
        married.setBackground(Color.white);
        married.setForeground(Color.black);
        married.setBounds(300,340,80,30);
        add(married);
       
         unmarried=new JRadioButton("Unmarried");
         unmarried.setBackground(Color.white);
        unmarried.setForeground(Color.black);
        unmarried.setBounds(400,340,100,30);
        add(unmarried);
        
          other=new JRadioButton("Other");
         other.setBackground(Color.white);
        other.setForeground(Color.black);
        other.setBounds(500,340,60,30);
        add(other);
        
        ButtonGroup maritalgroup=new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);
        
        JLabel address=new JLabel("ADDRESS:");
        address.setFont(new Font ("raleway",Font.BOLD,18));
        address.setBounds(100,380,200,30);
        add(address);
         addressTextField=new JTextField();
         addressTextField.setFont(new Font ("raleway",Font.BOLD,18));
        addressTextField.setBounds(300,380,280,30);
        add(addressTextField);
        
         JLabel city=new JLabel("CITY:");
        city.setFont(new Font ("raleway",Font.BOLD,18));
        city.setBounds(100,420,200,30);
        add(city);
         cityTextField=new JTextField();
         cityTextField.setFont(new Font ("raleway",Font.BOLD,18));
        cityTextField.setBounds(300,420,280,30);
        add(cityTextField);
        
           JLabel state=new JLabel("STATE:");
        state.setFont(new Font ("raleway",Font.BOLD,18));
        state.setBounds(100,460,200,30);
        add(state);
          stateTextField=new JTextField();
         stateTextField.setFont(new Font ("raleway",Font.BOLD,18));
        stateTextField.setBounds(300,460,280,30);
        add(stateTextField);
        
          JLabel pincode=new JLabel("PIN CODE:");
        pincode.setFont(new Font ("raleway",Font.BOLD,18));
        pincode.setBounds(100,500,200,30);
        add(pincode);
           pincodeTextField=new JTextField();
         pincodeTextField.setFont(new Font ("raleway",Font.BOLD,18));
        pincodeTextField.setBounds(300,500,280,30);
        add(pincodeTextField);
        
        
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
        String formno=" "+random;
        String name=nameTextField.getText();
        String fname=fnameTextField.getText();
        String dob=((JTextField)datechooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected())
        {
            gender="Male";
        }else if(female.isSelected()){
            gender="Female";
        }
        String email=emailTextField.getText();
        String marital=null;
         if(married.isSelected())
        {
            gender="Married";
        }else if(unmarried.isSelected()){
            gender="unmarried";
        }
        else if(other.isSelected()){
            gender="Other";
        }
         String address=addressTextField.getText();
         String city=cityTextField.getText();
         String state=stateTextField.getText();
          String pincode=pincodeTextField.getText();
          
          try{
              if(name.equals("")){
                  JOptionPane.showMessageDialog(null,"name is required");
              }else
              {
                  Conn c=new Conn();
                  String query="insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
              c.s.executeUpdate(query);
              setVisible(false);
              new SignupTwo(formno).setVisible(true);
              }
              
          }catch(Exception e){
              System.out.println(e);
          }
    }
    //"String'"+variable+"'String"
    public static void main(String[] args){
        new SignupOne();
    }
}
