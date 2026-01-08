package employee;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginPage implements ActionListener {

    JFrame f;
    JLabel l, l1, l2;
    JTextField t1;
    JPasswordField t2;
    JButton b;

    public LoginPage() {

        f = new JFrame("Login Page");
        f.setSize(600, 450);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l = new JLabel("Login Page");
        l.setBounds(200, 40, 300, 50);
        l.setFont(new Font("Arial", Font.BOLD, 35));
        l.setForeground(Color.ORANGE);
        f.add(l);

        l1 = new JLabel("Email ID :");
        l1.setBounds(100, 150, 150, 30);
        f.add(l1);

        t1 = new JTextField();
        t1.setBounds(250, 150, 250, 30);
        f.add(t1);

        l2 = new JLabel("Password :");
        l2.setBounds(100, 200, 150, 30);
        f.add(l2);

        t2 = new JPasswordField();
        t2.setBounds(250, 200, 250, 30);
        f.add(t2);

        b = new JButton("Login");
        b.setBounds(250, 270, 150, 40);
        b.addActionListener(this);
        f.add(b);
    }

    
    public void actionPerformed(ActionEvent e) {

        String email = t1.getText();
        String password = new String(t2.getPassword());

        if (email.equals("") || password.equals("")) {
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
                    "SELECT * FROM info WHERE email = ? AND password = ?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
           
                JOptionPane.showMessageDialog(f, "Login Successful");
                f.dispose();
            	new productimage();

            } else {
                JOptionPane.showMessageDialog(f, "Invalid Email or Password");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, ex.getMessage());
        }
    }
}
