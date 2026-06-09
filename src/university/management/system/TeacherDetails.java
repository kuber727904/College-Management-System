package university.management.system;



import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class TeacherDetails extends JFrame implements ActionListener{
    
    JFrame f;
    JLabel l1,l2,l3;
    JTable t1;
    JButton b1,b2,b3,l4,l5;
    JTextField t2;
    String x[] = {"Name","Father's Name","Age","Date of Birth","Address","Phone","Email","ClassX", "ClassXII", "Aadhar No","Qualification","Department","Employe ID"};
    String y[][] = new String[20][13];
    int i=0, j=0;
    TeacherDetails(){
        super("Teacher Details");
        setSize(1260,650);
        setLocation(150,90);
        setLayout(null);
        
        
        l1 = new JLabel("Enter EmployeID to delete Teacher");
        l1.setBounds(50,360,400,30);
        l1.setFont(new Font("serif",Font.BOLD,20));
        add(l1);
        
        t2 = new JTextField();
        t2.setBounds(380,360,200,30);
        add(t2);
        
        b1 = new JButton("Delete");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(600, 360, 100 ,30);
        add(b1);
            
        
        b2 = new JButton("Add Teacher");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(750,360,150,30);
        add(b2);
        
        
        b3 = new JButton("Update Teacher");
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.setBounds(940,360,150,30);
        add(b3);
        
        l4 = new JButton("Cancel");
        l4.setBackground(Color.BLACK);
        l4.setForeground(Color.WHITE);
        l4.setBounds(1120,360,110,30);
        add(l4);
        
        l5 = new JButton("Print");
        l5.setBackground(Color.BLACK);
        l5.setForeground(Color.WHITE);
        l5.setFont(new Font("serif",Font.BOLD,23));
        l5.setBounds(470,500,310,30);
        add(l5);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        l4.addActionListener(this);
        l5.addActionListener(this);
       
        
        try{
            Conn c1  = new Conn();
            String s1 = "select * from Teacher";
            ResultSet rs  = c1.s.executeQuery(s1);
            while(rs.next()){
                y[i][j++]=rs.getString("name");
                y[i][j++]=rs.getString("fname");
                y[i][j++]=rs.getString("age");
                y[i][j++]=rs.getString("dob");
                y[i][j++]=rs.getString("address");
                y[i][j++]=rs.getString("phone");
                y[i][j++]=rs.getString("email");
                y[i][j++]=rs.getString("classx");
                y[i][j++]=rs.getString("classxII");
                y[i][j++]=rs.getString("aadhar");
                y[i][j++]=rs.getString("EmployeID");
                y[i][j++]=rs.getString("Qualification");
                y[i][j++]=rs.getString("Department");
                
                i++;
                j=0;
            }
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        t1=new JTable();
        
        try{
            Conn c1  = new Conn();
            String s1 = "select * from Teacher";
            ResultSet rs  = c1.s.executeQuery(s1);
            t1.setModel(DbUtils.resultSetToTableModel(rs));
            
            }
            
        catch(Exception e){
            e.printStackTrace();
        }
        
        
        
        
        JScrollPane sp = new JScrollPane(t1);
        sp.setBounds(20,20,1200,330);
        add(sp);
        
        getContentPane().setBackground(Color.WHITE);
        
        b1.addActionListener(this);
    }
    public void actionPerformed(ActionEvent ae){
        
        Conn c1 = new Conn();
    
        if(ae.getSource() == b1){
            
            
        
            
            
            try{
                
                String a = t2.getText();
                String q = "delete from Teacher where EmployeID = '"+a+"'";
               
                c1.s.executeUpdate(q);
                this.setVisible(false);
                new TeacherDetails().setVisible(true);
            }catch(Exception e){
                e.printStackTrace();
            
            }
    
        }else if(ae.getSource() == l5) {
                    
                    
         try{
                
                
                t1.print();
                
                this.setVisible(false);
                new TeacherDetails();
            }catch(Exception e){
                e.printStackTrace();
            
            }
        }else if(ae.getSource() == b2){
            new Addteacher();
            this.setVisible(false);
        }else if(ae.getSource() == b3){
            new UpdateFaculty().setVisible(true);
            this.setVisible(false);
        
        
            
            
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new TeacherDetails().setVisible(true);
    }
    
}
