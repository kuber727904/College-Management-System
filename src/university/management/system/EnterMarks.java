package university.management.system;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class EnterMarks extends JFrame implements ActionListener{

    JLabel l1,l3,l4,l5;
    JTextField t2,t3,t4,t5,t6,t7,t8,t9,t10,t11,t12,t13,t14,t15;
    JButton b1;
    Choice Rollno;
    JComboBox c11;

    EnterMarks(){

        setSize(600,650);
        setLocation(440,130);
        setLayout(null);

        l1 = new JLabel("Enter marks of Student");
        l1.setFont(new Font("serif", Font.BOLD, 25));
        l1.setBounds(160,0,500,80);
        add(l1);

       JLabel lblrollno = new JLabel("Search roll number");
        lblrollno.setBounds(90, 110, 200, 20);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);

        Rollno = new Choice();
        Rollno.setBounds(290, 110, 200, 20);
        add(Rollno);

        try {
            Conn c1 = new Conn();
            ResultSet rs = c1.s.executeQuery("Select*from student");
            while (rs.next()) {
                Rollno.add(rs.getString("Rollno"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        l5=new JLabel("Select Semester");
        l5.setBounds(90,150,150,30);
	l5.setFont(new Font("serif",Font.BOLD,20));
        add(l5);
            
        String course[] = {"1st Semester","2nd Semester","3rd Semester","4th Semester","5th Semester","6th Semester","7th Semester","8th Semester"};
        c11 = new JComboBox(course);
        c11.setBackground(Color.WHITE);
        c11.setBounds(290,150,200,30);
        add(c11);

        l3 = new JLabel("Enter Subject");
        l3.setFont(new Font("serif",Font.BOLD,20));
        l3.setBounds(130,250,200,40);
        add(l3);

        l4 = new JLabel("Enter Marks");
        l4.setBounds(330,250,200,40);
        l4.setFont(new Font("serif",Font.BOLD,20));
        add(l4);

        t2 = new JTextField();
        t2.setBounds(90,300,200,20);
        add(t2);

        t3 = new JTextField();
        t3.setBounds(290,300,200,20);
        add(t3);

        t4 = new JTextField();
        t4.setBounds(90,330,200,20);
        add(t4);

        t5 = new JTextField();
        t5.setBounds(290,330,200,20);
        add(t5);

        t6 = new JTextField();
        t6.setBounds(90,360,200,20);
        add(t6);

        t7 = new JTextField();
        t7.setBounds(290,360,200,20);
        add(t7);

        t8 = new JTextField();
        t8.setBounds(90,390,200,20);
        add(t8);

        t9 = new JTextField();
        t9.setBounds(290,390,200,20);
        add(t9);

        t10 = new JTextField();
        t10.setBounds(90,420,200,20);
        add(t10);

        t11 = new JTextField();
        t11.setBounds(290,420,200,20);
        add(t11);
        
        t12 = new JTextField();
        t12.setBounds(90,450,200,20);
        add(t12);

        t13 = new JTextField();
        t13.setBounds(290,450,200,20);
        add(t13);
        
        t14 = new JTextField();
        t14.setBounds(90,480,200,20);
        add(t14);

        t15 = new JTextField();
        t15.setBounds(290,480,200,20);
        add(t15);
        
        

        

        b1 = new JButton("Submit");
        b1.setBounds(220,530,150,30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        add(b1);

        b1.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae){
        
        try{
            if(ae.getSource() == b1){
                Conn c1 = new Conn();
                String rollno = Rollno.getSelectedItem();

                String s1 = "insert into subject values('"+Rollno.getSelectedItem()+"','"+c11.getSelectedItem()+"','"+t2.getText()+"','"+t4.getText()+"','"+t6.getText()+"','"+t8.getText()+"','"+t10.getText()+"','"+t12.getText()+"','"+t14.getText()+"')";
                String s2 = "insert into marks values('"+Rollno.getSelectedItem()+"','"+c11.getSelectedItem()+"','"+t3.getText()+"','"+t5.getText()+"','"+t7.getText()+"','"+t9.getText()+"','"+t11.getText()+"','"+t13.getText()+"','"+t15.getText()+"')";

                c1.s.executeUpdate(s1);
                c1.s.executeUpdate(s2);
                
                JOptionPane.showMessageDialog(null,"Marks Inserted Successfully");
                this.setVisible(false);

            }
        }catch(Exception e){}
    }

    public static void main(String[] args){
        new EnterMarks().setVisible(true);
    }
}