package university.management.system;



import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FacultyleaveDetails extends JFrame implements ActionListener{
    
    JFrame f;
    Choice EmployeID;
    JTable t1;
    JButton b2,l4,l5;
    
    
    FacultyleaveDetails(){
        super("Faculty Leave Details");
        setSize(1260,650);
        setLocation(150,90);
        setLayout(null);
        
        
        JLabel lblrollno = new JLabel("Search EmployeID");
        lblrollno.setBounds(50,360,210,30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);

        EmployeID = new Choice();
        EmployeID.setBounds(50,400,210,30);
        add(EmployeID);

        try {
            Conn c1 = new Conn();
            ResultSet rs = c1.s.executeQuery("Select*from teacher");
            while (rs.next()) {
                EmployeID.add(rs.getString("EmployeID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
            
        
        b2=new JButton("Search");
        b2.setBounds(50, 450, 210, 30);
        b2.addActionListener(this);
        add(b2);
        
        l4 = new JButton("Cancel");
        
        l4.setBounds(1000,450,210,30);
        add(l4);
        
        l5 = new JButton("Print");
        
        
        l5.setBounds(1000,390,210,30);
        add(l5);
        
        
       
        
        l4.addActionListener(this);
        l5.addActionListener(this);
       
        
        try{
            Conn c1  = new Conn();
            String s1 = "select * from FacultyLeave";
            ResultSet rs  = c1.s.executeQuery(s1);
            while(rs.next()){
                
            }
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        t1=new JTable();
        
        try{
            Conn c1  = new Conn();
            String s1 = "select * from FacultyLeave";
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
        
        
    }
    public void actionPerformed(ActionEvent ae){
        
        Conn c1 = new Conn();
    
        if(ae.getSource() == b2){
            
            
        
            
            
            try{
                
                
                String q = "select*from FacultyLeave where EmployeID = '"+EmployeID.getSelectedItem()+"'";
               
                
                ResultSet rs  = c1.s.executeQuery(q);
            
                t1.setModel(DbUtils.resultSetToTableModel(rs));
                
            }catch(Exception e){
                e.printStackTrace();
            
            }
    
        }else if(ae.getSource() == l5) {
                    
                    
         try{
                
                
                t1.print();
                
                this.setVisible(false);
                new FacultyleaveDetails().setVisible(true);
            }catch(Exception e){
                e.printStackTrace();
            
            }
        
        
        
        
            
            
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new FacultyleaveDetails().setVisible(true);
    }
    
}

