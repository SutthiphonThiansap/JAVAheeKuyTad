package Lib;
import java.awt.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Form1
{
    public Form1() 
    {
        JFrame f = new JFrame("Login");
        Container cp = f.getContentPane();

        JLabel user = new JLabel("USER : ");
        user.setBounds(65,30,80,25);
        cp.add(user);
        JTextField u = new JTextField();
        u.setBounds(110,30,150,25);
        cp.add(u);

        JLabel pass = new JLabel("PASSWORD : ");
        pass.setBounds(30,65,80,25);
        cp.add(pass);
        JPasswordField password = new JPasswordField();
        password.setBounds(110,65,150,25);
        cp.add(password); 

        JButton login = new JButton("LOGIN");
        login.setBounds(120, 100, 100, 30);
        cp.add(login);

        f.setLocationRelativeTo(null);
        f.setLayout(null);
        f.setSize(400,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
