package employee;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class productimage implements ActionListener {

    JFrame f;
    JLabel title, subtitle, imgLabel;
    JButton empBtn, salBtn;  

    public productimage() {

        f = new JFrame("Employee Payroll System");
        f.setSize(1200, 700);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        title = new JLabel("Employee Payroll System");
        title.setBounds(350, 20, 600, 50);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(new Color(0, 102, 204));
        f.add(title);

        
        subtitle = new JLabel("Welcome to Payroll Dashboard");
        subtitle.setBounds(450, 70, 400, 30);
        subtitle.setFont(new Font("Arial", Font.ITALIC, 18));
        f.add(subtitle);

        
        ImageIcon icon = new ImageIcon(
                "C:\\Users\\nkkis\\Downloads\\employee.png"
        );
        Image scaledImg = icon.getImage().getScaledInstance(
                1100, 450, Image.SCALE_SMOOTH
        );
        imgLabel = new JLabel(new ImageIcon(scaledImg));
        imgLabel.setBounds(50, 120, 1100, 450);
        f.add(imgLabel);

       
        empBtn = new JButton("Employee Details");
        empBtn.setBounds(400, 590, 180, 40);
        empBtn.addActionListener(this);
        f.add(empBtn);

       
        salBtn = new JButton("Salary Details");
        salBtn.setBounds(620, 590, 180, 40);
        salBtn.addActionListener(this);
        f.add(salBtn);
    }

   
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == empBtn) {
            new employeedetailspage();  
        }

        if (e.getSource() == salBtn) {
            new salarycalculationpage();
        }
    }
}
