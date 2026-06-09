package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 

public class Project extends JFrame implements ActionListener {
    
    Project(){
        setSize(1540,850);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/s1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1500, 750, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        add(image);  
        
        JMenuBar mb=new JMenuBar();
        
        //New Information
        JMenu newInformation=new JMenu("New Information");
        newInformation.setForeground(Color.BLUE);
        mb.add(newInformation);
        
        JMenuItem FacultyInfo=new JMenuItem ("New Faculty Informatin");
        FacultyInfo.setBackground(Color.WHITE);
        FacultyInfo.addActionListener(this);
        newInformation.add(FacultyInfo);
        
        JMenuItem StudentInfo=new JMenuItem ("New Student Informatin");
        StudentInfo.setBackground(Color.WHITE);
        StudentInfo.addActionListener(this);
        newInformation.add(StudentInfo);
        
        //Details
        JMenu Details=new JMenu("View Details");
        Details.setForeground(Color.RED);
        mb.add(Details);
        
        JMenuItem FacultyDetails=new JMenuItem ("View Faculty Details");
        FacultyDetails.setBackground(Color.WHITE);
        FacultyDetails.addActionListener(this);
        Details.add(FacultyDetails);
        
        JMenuItem StudentDetails=new JMenuItem ("View Student Details");
        StudentDetails.setBackground(Color.WHITE);
        StudentDetails.addActionListener(this);
        Details.add(StudentDetails);
        
        //Leave
        JMenu Leave=new JMenu("Apply Leave");
        Leave.setForeground(Color.BLUE);
        mb.add(Leave);
        
        JMenuItem FacultyLeave=new JMenuItem ("Faculty Leave");
        FacultyLeave.setBackground(Color.WHITE);
        FacultyLeave.addActionListener(this);
        Leave.add(FacultyLeave);
        
        JMenuItem StudentLeave=new JMenuItem ("Student Leave");
        StudentLeave.setBackground(Color.WHITE);
        StudentLeave.addActionListener(this);
        Leave.add(StudentLeave);
        
        
        //Leave DetailsDetails
        JMenu LeaveDetails=new JMenu("Leave Details");
        LeaveDetails.setForeground(Color.RED);
        mb.add(LeaveDetails);
        
        JMenuItem FacultyLeaveDetails=new JMenuItem ("Faculty Leave Details");
        FacultyLeaveDetails.setBackground(Color.WHITE);
        FacultyLeaveDetails.addActionListener(this);
        LeaveDetails.add(FacultyLeaveDetails);
        
        JMenuItem StudentLeaveDetails=new JMenuItem ("Student Leave Details");
        StudentLeaveDetails.addActionListener(this);
        StudentLeaveDetails.setBackground(Color.WHITE);
        LeaveDetails.add(StudentLeaveDetails);
        
        
        //Exams
        JMenu Exam=new JMenu("Examination");
        Exam.setForeground(Color.BLUE);
        mb.add(Exam);
        
        JMenuItem ExaminationDetails=new JMenuItem ("Examination Results");
        ExaminationDetails.addActionListener(this);
        ExaminationDetails.setBackground(Color.WHITE);
        Exam.add(ExaminationDetails);
        
        JMenuItem Entermarks=new JMenuItem ("Enter Marks");
        Entermarks.setBackground(Color.WHITE);
        Entermarks.addActionListener(this);
        Exam.add(Entermarks);
        
        //UpdateInfo
        JMenu UpdateInfo=new JMenu("Update Details");
        UpdateInfo.setForeground(Color.RED);
        mb.add(UpdateInfo);
        
        JMenuItem UpdateFacultyInfo=new JMenuItem ("Update Faculty Details");
        UpdateFacultyInfo.setBackground(Color.WHITE);
        UpdateFacultyInfo.addActionListener(this);
        UpdateInfo.add(UpdateFacultyInfo);
        
        JMenuItem UpdateStudentInfo=new JMenuItem ("Update Student Details");
        UpdateStudentInfo.setBackground(Color.WHITE);
        UpdateStudentInfo.addActionListener(this);
        UpdateInfo.add(UpdateStudentInfo);
        
        //Fees
        JMenu Fees=new JMenu("Fees Details");
        Fees.setForeground(Color.BLUE);
        mb.add(Fees);
        
        JMenuItem FeeStructure=new JMenuItem ("Fee Structure");
        FeeStructure.setBackground(Color.WHITE);
        FeeStructure.addActionListener(this);
        Fees.add(FeeStructure);
        
        
        
        JMenuItem FeesForm=new JMenuItem ("Student Fees Form");
        FeesForm.setBackground(Color.WHITE);
        FeesForm.addActionListener(this);
        Fees.add(FeesForm);
        
        JMenuItem StudentFeesDetails=new JMenuItem ("Student Fees Details");
        StudentFeesDetails.setBackground(Color.WHITE);
        StudentFeesDetails.addActionListener(this);
        Fees.add(StudentFeesDetails);
        
        
        //Utility
        JMenu Utility=new JMenu("Utility");
        Utility.setForeground(Color.RED);
        mb.add(Utility);
        
        JMenuItem Notepad=new JMenuItem ("Notepad");
        Notepad.setBackground(Color.WHITE);
        Notepad.addActionListener(this);
        Utility.add(Notepad);
        
        JMenuItem calc=new JMenuItem ("Calculater");
        calc.setBackground(Color.WHITE);
        calc.addActionListener(this);
        Utility.add(calc);
        
        //Exit
        JMenu Exit=new JMenu("Exit");
        Exit.setForeground(Color.BLUE);
        mb.add(Exit);
        
        JMenuItem ex=new JMenuItem ("Exit");
        ex.setBackground(Color.WHITE);
        ex.addActionListener(this);
        Exit.add(ex);
           
        setJMenuBar(mb);
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        String msg=ae.getActionCommand();
        
        if(msg.equals("Exit")){
            setVisible(false);
        }else if (msg.equals("Calculater")){
            try{
                Runtime.getRuntime().exec("calc.exe");
            }catch(Exception e){
                
            }
        }else if (msg.equals("Notepad")){
            try{
                Runtime.getRuntime().exec("Notepad.exe");
            }catch(Exception e){
                
            }
        }else if(msg.equals("New Faculty Informatin")){
            new Addteacher();
        }else if(msg.equals("New Student Informatin")){
            new Addstudent();
        }else if(msg.equals("View Faculty Details")){
            new TeacherDetails().setVisible(true);
        }else if(msg.equals("View Student Details")){
            new StudentsDetails().setVisible(true);
        }else if(msg.equals("Faculty Leave")){
            new FacultyLeave().setVisible(true);
        }else if(msg.equals("Student Leave")){
            new StudentLeave().setVisible(true);
        }
        else if(msg.equals("Student Leave Details")){
            new StudentLeaveDetails().setVisible(true);
        }
        else if(msg.equals("Faculty Leave Details")){
            new FacultyleaveDetails().setVisible(true);
        }
        else if(msg.equals("Update Faculty Details")){
            new UpdateFaculty();
        }
        else if(msg.equals("Update Student Details")){
            new UpdateStudent();
        }else if(msg.equals("Enter Marks")){
            new EnterMarks().setVisible(true);
        }else if(msg.equals("Examination Results")){
            new ExaminationDetails().setVisible(true);
        }else if(msg.equals("Fee Structure")){
            new FeeStructure().setVisible(true);
        }else if(msg.equals("Student Fees Form")){
            new FeeForm().setVisible(true);
        }else if(msg.equals("Student Fees Details")){
            new FeesDetails().setVisible(true);
        }
    }
    public static void main(String[] args) {
        new Project();
    }
    
}
