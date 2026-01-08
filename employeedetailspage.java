package employee;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class employeedetailspage implements ActionListener {

    JFrame f;
    JTextField t1, t2, t3, t4, t5;
    JButton b;

    public employeedetailspage() {

        f = new JFrame("Employee Details");
        f.setSize(600, 500);
        f.setLayout(null);
        f.setVisible(true);

        addLabel("Employee ID", 80, 80);
        t1 = addText(260, 80);

        addLabel("Employee Name", 80, 130);
        t2 = addText(260, 130);

        addLabel("Days Worked", 80, 180);
        t3 = addText(260, 180);

        addLabel("Days Absent", 80, 230);
        t4 = addText(260, 230);

        addLabel("Overtime Hours", 80, 280);
        t5 = addText(260, 280);

        b = new JButton("Save Employee Details");
        b.setBounds(200, 350, 220, 40);
        b.addActionListener(this);
        f.add(b);
    }

    JLabel addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text + " :");
        l.setBounds(x, y, 150, 30);
        f.add(l);
        return l;
    }

    JTextField addText(int x, int y) {
        JTextField t = new JTextField();
        t.setBounds(x, y, 200, 30);
        f.add(t);
        return t;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            Connection c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee",
                    "root",
                    "Sona123"
            );

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO employee_details(emp_id, emp_name, days_worked, days_absent, overtime_hours) VALUES (?,?,?,?,?)"
            );

            ps.setString(1, t1.getText());
            ps.setString(2, t2.getText());
            ps.setInt(3, Integer.parseInt(t3.getText()));
            ps.setInt(4, Integer.parseInt(t4.getText()));
            ps.setInt(5, Integer.parseInt(t5.getText()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(f, "Employee Details Saved");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, ex.getMessage());
        }
    }
}
