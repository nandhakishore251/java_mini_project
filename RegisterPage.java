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
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegisterPage implements ActionListener {

    JFrame f;
    JLabel l, l1, l2, l3, l4;
    JTextField t1, t2, t3;
    JPasswordField t4;
    JButton b;

    public RegisterPage() {

        f = new JFrame("Register Page");
        f.setSize(600, 500);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l = new JLabel("Register Page");
        l.setBounds(170, 30, 300, 50);
        l.setFont(new Font("Arial", Font.BOLD, 35));
        l.setForeground(Color.ORANGE);
        f.add(l);

        l1 = new JLabel("Full Name :");
        l1.setBounds(80, 120, 150, 30);
        f.add(l1);

        t1 = new JTextField();
        t1.setBounds(240, 120, 250, 30);
        f.add(t1);

        l2 = new JLabel("Phone No :");
        l2.setBounds(80, 170, 150, 30);
        f.add(l2);

        t2 = new JTextField();
        t2.setBounds(240, 170, 250, 30);
        f.add(t2);

        l3 = new JLabel("Email ID :");
        l3.setBounds(80, 220, 150, 30);
        f.add(l3);

        t3 = new JTextField();
        t3.setBounds(240, 220, 250, 30);
        f.add(t3);

        l4 = new JLabel("Password :");
        l4.setBounds(80, 270, 150, 30);
        f.add(l4);

        t4 = new JPasswordField();
        t4.setBounds(240, 270, 250, 30);
        f.add(t4);

        b = new JButton("Register");
        b.setBounds(240, 330, 150, 40);
        b.addActionListener(this);
        f.add(b);
    }

    public static void main(String[] args) {
        new RegisterPage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	JOptionPane.showMessageDialog(f, "Registered Successfully");


        String name = t1.getText();
        String phone = t2.getText();
        String email = t3.getText();
        String password = new String(t4.getPassword());

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(f, "Fill all fields");
            return;
        }

        try {
            Connection c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee",
                    "root",
                    "Sona123"
            );

            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO info(name, phone, email, password) VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, password);

            ps.executeUpdate();
            ps.executeUpdate();

            JOptionPane.showMessageDialog(f, "Registered Successfully");

            f.dispose();
            new LoginPage();


            JOptionPane.showMessageDialog(f, "Registered Successfully");

            f.dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, ex.getMessage());
        }
    }
}
