package employee;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class salarycalculationpage implements ActionListener {

    JFrame f;
    JLabel l1, l2, l3, l4, l5, l6, l7;
    JTextField t1, t2, t3, t4, t5, t6;
    JButton b1, b2;

    // Salary constants
    int DAILY_SALARY = 1000;
    int OVERTIME_RATE = 200;

    public salarycalculationpage() {

        f = new JFrame("Salary Calculation");
        f.setSize(650, 550);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l1 = new JLabel("Salary Calculation");
        l1.setBounds(200, 20, 300, 40);
        l1.setFont(new Font("Arial", Font.BOLD, 30));
        l1.setForeground(Color.BLUE);
        f.add(l1);

        l2 = new JLabel("Employee ID:");
        l2.setBounds(80, 90, 150, 30);
        f.add(l2);

        t1 = new JTextField();
        t1.setBounds(280, 90, 220, 30);
        f.add(t1);

        l3 = new JLabel("Employee Name:");
        l3.setBounds(80, 140, 150, 30);
        f.add(l3);

        t2 = new JTextField();
        t2.setBounds(280, 140, 220, 30);
        f.add(t2);

        l4 = new JLabel("Days Worked:");
        l4.setBounds(80, 190, 150, 30);
        f.add(l4);

        t3 = new JTextField();
        t3.setBounds(280, 190, 220, 30);
        f.add(t3);

        l5 = new JLabel("Overtime Hours:");
        l5.setBounds(80, 240, 150, 30);
        f.add(l5);

        t4 = new JTextField();
        t4.setBounds(280, 240, 220, 30);
        f.add(t4);

        l6 = new JLabel("Overtime Salary:");
        l6.setBounds(80, 290, 150, 30);
        f.add(l6);

        t5 = new JTextField();
        t5.setBounds(280, 290, 220, 30);
        t5.setEditable(false);
        f.add(t5);

        l7 = new JLabel("Total Month Salary:");
        l7.setBounds(80, 340, 180, 30);
        f.add(l7);

        t6 = new JTextField();
        t6.setBounds(280, 340, 220, 30);
        t6.setEditable(false);
        f.add(t6);

        b1 = new JButton("Calculate");
        b1.setBounds(140, 410, 150, 40);
        b1.addActionListener(this);
        f.add(b1);

        b2 = new JButton("Save");
        b2.setBounds(330, 410, 150, 40);
        b2.addActionListener(this);
        f.add(b2);
    }

   
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            try {
                int days = Integer.parseInt(t3.getText());
                int overtime = Integer.parseInt(t4.getText());

                int basicSalary = days * DAILY_SALARY;
                int overtimeSalary = overtime * OVERTIME_RATE;
                int totalSalary = basicSalary + overtimeSalary;

                t5.setText(String.valueOf(overtimeSalary));
                t6.setText(String.valueOf(totalSalary));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Enter valid numbers");
            }
        }

        if (e.getSource() == b2) {
            try {
                Connection c = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/employee",
                        "root",
                        "Sona123"
                );

                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO salary(emp_id, emp_name, days_worked, overtime_hours, total_salary) VALUES (?,?,?,?,?)"
                );

                ps.setString(1, t1.getText());
                ps.setString(2, t2.getText());
                ps.setInt(3, Integer.parseInt(t3.getText()));
                ps.setInt(4, Integer.parseInt(t4.getText()));
                ps.setInt(5, Integer.parseInt(t6.getText()));

                ps.executeUpdate();

                JOptionPane.showMessageDialog(f, "Salary Saved Successfully");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        }
    }
}
