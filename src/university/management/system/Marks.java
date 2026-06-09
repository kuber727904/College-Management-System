package university.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Marks extends JFrame{

   
   String rollno;
    
   
   
   
   Marks(String rollno){
       this.rollno=rollno;
       
       setSize(500,600);
       setLocation(500,100);
       setLayout(null);
       
       getContentPane().setBackground(Color.WHITE);
       
        JLabel A = new JLabel("SUGUNA INSTITUTION");
        A.setBounds(130, 20, 500, 25);
        A.setFont(new Font("serif", Font.BOLD, 20));
        add(A);
       
       
        JLabel B = new JLabel("RESULT OF EXAMINATION");
        B.setBounds(110, 60, 500, 20);
        B.setFont(new Font("serif", Font.BOLD, 20));
        add(B);
        
        JLabel C = new JLabel();
        C.setBounds(100, 140, 500, 20);
        C.setFont(new Font("serif", Font.BOLD, 20));
        add(C);
       
        
       
        JLabel sub1 = new JLabel();
        sub1.setBounds(100, 200, 500, 20);
        sub1.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub1);
        
        
        JLabel sub2 = new JLabel();
        sub2.setBounds(100, 240, 500, 20);
        sub2.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub2);
        
        JLabel sub3 = new JLabel();
        sub3.setBounds(100, 280, 500, 20);
        sub3.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub3);
        
        JLabel sub4 = new JLabel();
        sub4.setBounds(100, 320, 200, 20);
        sub4.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub4);
        
        JLabel sub5 = new JLabel();
        sub5.setBounds(100, 360, 200, 20);
        sub5.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub5);
        
        JLabel sub6 = new JLabel();
        sub6.setBounds(100, 400, 200, 20);
        sub6.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub6);
        
        JLabel sub7 = new JLabel();
        sub7.setBounds(100, 440, 250, 20);
        sub7.setFont(new Font("serif", Font.PLAIN, 20));
        add(sub7);
        
        
   
   try{
           Conn c = new Conn();
           
           
           
           ResultSet rs1 = c.s.executeQuery("select * from subject where rollno='"+rollno+"'");
           
           while(rs1.next()){
               sub1.setText(rs1.getString("subject1"));
               sub2.setText(rs1.getString("subject2"));
               sub3.setText(rs1.getString("subject3"));
               sub4.setText(rs1.getString("subject4"));
               sub5.setText(rs1.getString("subject5"));
               sub6.setText(rs1.getString("subject6"));
               sub7.setText(rs1.getString("subject7"));
               
               
           }
           
           ResultSet rs2 = c.s.executeQuery("select * from marks where rollno='"+rollno+"'");
           
           while(rs2.next()){
               sub1.setText(sub1.getText()+" ----->  "+rs2.getString("marks1"));
               sub2.setText(sub2.getText()+" ----->  "+rs2.getString("marks2"));
               sub3.setText(sub3.getText()+" ----->  "+rs2.getString("marks3"));
               sub4.setText(sub4.getText()+" ----->  "+rs2.getString("marks4"));
               sub5.setText(sub5.getText()+" ----->  "+rs2.getString("marks5"));
               sub6.setText(sub6.getText()+" ----->  "+rs2.getString("marks6"));
               sub7.setText(sub7.getText()+" ----->"+rs2.getString("marks7"));
               C.setText(rs2.getString("semester"));
               
               
           }
         
       }catch(Exception e){
           e.printStackTrace();
       }
   }

   public void mark(String s){
   }
   
   public static void main(String[] args){
       new Marks("");
}
}
