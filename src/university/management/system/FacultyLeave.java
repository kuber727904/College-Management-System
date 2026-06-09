package university.management.system;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.text.SimpleDateFormat;

import com.toedter.calendar.JDateChooser;

public class FacultyLeave extends JFrame implements ActionListener {

    Choice Empno, ctime;
    JDateChooser dcDate;
    JButton Submit, Cancel;

    FacultyLeave() {

        setSize(500, 500);
        setLocation(510,160);
        setLayout(null);
        getContentPane().setBackground(Color.white);

        JLabel heading = new JLabel("Apply Leave (Faculty)");
        heading.setBounds(40, 50, 300, 30);
        heading.setFont(new Font("serif", Font.BOLD, 20));
        add(heading);

        JLabel lblrollno = new JLabel("Search EmployeID");
        lblrollno.setBounds(60, 100, 200, 20);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);

        Empno = new Choice();
        Empno.setBounds(60, 130, 200, 20);
        add(Empno);

        try {
            Conn c1 = new Conn();
            ResultSet rs = c1.s.executeQuery("Select*from Teacher");
            while (rs.next()) {
                Empno.add(rs.getString("EmployeID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(60, 170, 200, 20);
        lbldate.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldate);

        dcDate = new JDateChooser();
        dcDate.setBounds(60, 200, 150, 20);
        add(dcDate);

        JLabel lbltime = new JLabel("Time Duration");
        lbltime.setBounds(60, 240, 200, 20);
        lbltime.setFont(new Font("serif", Font.BOLD, 20));
        add(lbltime);

        ctime = new Choice();
        ctime.setBounds(60, 275, 200, 20);
        ctime.add("Full day");
        ctime.add("Half day");
        add(ctime);

        Submit = new JButton("Submit");
        Submit.setBackground(Color.BLACK);
        Submit.setForeground(Color.WHITE);
        Submit.addActionListener(this);
        Submit.setFont(new Font("serif", Font.BOLD, 20));
        Submit.setBounds(60, 350, 100, 25);
        add(Submit);

        Cancel = new JButton("Cancel");
        Cancel.setBackground(Color.BLACK);
        Cancel.setForeground(Color.WHITE);
        Cancel.setFont(new Font("serif", Font.BOLD, 20));
        Cancel.addActionListener(this);
        Cancel.setBounds(200, 350, 100, 25);
        add(Cancel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Submit) {
            String EmployeID = Empno.getSelectedItem();
            String date1 = new SimpleDateFormat("yyyy-MM-dd").format(dcDate.getDate());
            String Duration = ctime.getSelectedItem();
            String q = "INSERT INTO Facultyleave (EmployeID, date1, duration) VALUES ('" + EmployeID + "', '" + date1 + "', '" + Duration + "')";

            try {
                Conn c = new Conn();
                c.s.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Leave Confirmed");
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new FacultyLeave().setVisible(true);
    }
}