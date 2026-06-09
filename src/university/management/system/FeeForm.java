package university.management.system;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class FeeForm extends JFrame implements ActionListener{

    JLabel contentPane;
    JTextField t1,t2,t3,t4;
   JComboBox comboBox, comboBox_1, comboBox_2, comboBox_3;
    JButton b1,b2;
    Choice c1;

    public static void main(String[] args) {
        new FeeForm().setVisible(true);
    }


    public FeeForm() {
        super("Student Fee Form");
	setBounds(480, 100, 550, 480);
	contentPane = new JLabel();
	
	setContentPane(contentPane);
	contentPane.setLayout(null);
        
	c1 = new Choice();
        c1.setForeground(new Color(47, 79, 79));
	c1.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            while(rs.next()){
                c1.add(rs.getString("Rollno"));
            }
        }catch(Exception e) { }
        
	JLabel l1 = new JLabel("Select Roll No");
	l1.setForeground(new Color(25, 25, 112));
	l1.setFont(new Font("Tahoma", Font.BOLD, 14));
	l1.setBounds(120, 63, 102, 22);
	contentPane.add(l1);

	JLabel l2 = new JLabel("Name");
	l2.setForeground(new Color(25, 25, 112));
	l2.setFont(new Font("Tahoma", Font.BOLD, 14));
	l2.setBounds(120, 97, 102, 22);
	contentPane.add(l2);

	JLabel l3 = new JLabel("FName");
	l3.setForeground(new Color(25, 25, 112));
	l3.setFont(new Font("Tahoma", Font.BOLD, 14));
	l3.setBounds(120, 130, 102, 22);
	contentPane.add(l3);

	JLabel l4 = new JLabel("Branch");
	l4.setForeground(new Color(25, 25, 112));
	l4.setFont(new Font("Tahoma", Font.BOLD, 14));
	l4.setBounds(120, 209, 102, 22);
	contentPane.add(l4);

        JLabel l5 = new JLabel("Semester");
	l5.setForeground(new Color(25, 25, 112));
	l5.setFont(new Font("Tahoma", Font.BOLD, 14));
	l5.setBounds(120, 242, 102, 22);
	contentPane.add(l5);

	JLabel l6 = new JLabel("Total Payable");
	l6.setForeground(new Color(25, 25, 112));
	l6.setFont(new Font("Tahoma", Font.BOLD, 14));
	l6.setBounds(120, 275, 102, 22);
	contentPane.add(l6);

	c1.setBounds(250, 66, 156, 20);
	contentPane.add(c1);

	t2 = new JTextField();
	
	t2.setBounds(250, 100, 156, 20);
	contentPane.add(t2);

	t3 = new JTextField();
	
	t3.setBounds(250, 133, 156, 20);
	contentPane.add(t3);
        
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from student where Rollno = '"+c1.getSelectedItem()+"'");
            while(rs.next()){
                t2.setText(rs.getString("Name"));
                t3.setText(rs.getString("Fname"));
            }
        }catch(Exception e){
            e.printStackTrace();
          
        }
        
        c1.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie) {
                try{
                   Conn c5=new Conn();
                   String q = "select * from student where Rollno = '"+c1.getSelectedItem()+"'";
                   ResultSet rs=c5.s.executeQuery(q);
                   while(rs.next()){
                       t2.setText(rs.getString("Name"));
                       t3.setText(rs.getString("Fname"));
                       
                   }
                }catch (Exception e) {
                    e.printStackTrace();
                }
                
            }
        
        });
        
        
        

	comboBox = new JComboBox();
	comboBox.setModel(new DefaultComboBoxModel(new String[] { "Mechanical", "CSE", "IT", "AI&DS", "Agri", "ECE" }));
	
	comboBox.setBounds(250, 211, 154, 20);
	contentPane.add(comboBox);

	comboBox_2 = new JComboBox();
	comboBox_2.setModel(
			new DefaultComboBoxModel(new String[] { "1st", "2nd", "3rd", "4th", "5th", "6th", "7th", "8th" }));
	
	comboBox_2.setBounds(250, 244, 154, 20);
	contentPane.add(comboBox_2);
        
        t1 = new JTextField();
	
	t1.setBounds(250, 275, 154, 20);
        add(t1);
        
	b1 = new JButton("Pay");
	b1.addActionListener(this);
	b1.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	b1.setBounds(150, 321, 111, 33);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
	contentPane.add(b1);

	b2 = new JButton("Back");
	b2.addActionListener(this);
	b2.setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	b2.setBounds(260, 321, 111, 33);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
	contentPane.add(b2);

	JLabel l7 = new JLabel("Course");
	l7.setForeground(new Color(25, 25, 112));
	l7.setFont(new Font("Tahoma", Font.BOLD, 14));
	l7.setBounds(120, 173, 102, 22);
	contentPane.add(l7);

	comboBox_3 = new JComboBox();
	comboBox_3.setModel(new DefaultComboBoxModel(
			new String[] { "B.Tech", "B.E" }));
	
	comboBox_3.setBounds(250, 176, 154, 20);
	contentPane.add(comboBox_3);

	JPanel panel = new JPanel();
	panel.setBorder(new TitledBorder(new LineBorder(new Color(102, 205, 170), 2, true), "Fee-Form",
			TitledBorder.LEADING, TitledBorder.TOP, null, new Color(30, 144, 255)));
	panel.setBackground(new Color(211, 211, 211));
	panel.setBounds(10, 38, 515, 380);
        
        contentPane.setBackground(Color.WHITE);
        panel.setBackground(Color.WHITE);
        
	contentPane.add(panel);

    }
    
    public void actionPerformed(ActionEvent ae){
        try{
           
            if(ae.getSource() == b1){
                String rollno = c1.getSelectedItem();
                String name = t2.getText();
                String Fname = t3.getText();
		String Course=(String) comboBox_3.getSelectedItem();
		String Branch= (String) comboBox.getSelectedItem();
		String Semester=(String) comboBox_2.getSelectedItem();
		String fee_paid = t1.getText();
                try{
                Conn con = new Conn();
                
                String sql = "insert into feeform values('" + rollno + "', '" + name + "', '" + Fname + "','" + Course + "','" + Branch + "','" + Semester + "','" + fee_paid + "')";
		con.s.executeUpdate(sql);
                
                

		
                    JOptionPane.showMessageDialog(null, "Successfully Paid");
                    this.setVisible(false);
                
		
                }catch(Exception e){
                    e.printStackTrace();
                }
            }
            
            if(ae.getSource() == b2){
                this.setVisible(false);
            }
        }catch(Exception e){
            
        }
    }
}

