package Lib;
import java.awt.*;
import javax.swing.*;

public class Form1 
{
    public Form1()
    {
        JFrame f = new JFrame("Login");
        f.setLocationRelativeTo(null);
        f.setLayout(null);
        f.setSize(400,300);
        Container cp = f.getContentPane();


        JLabel u = new JLabel("USER : ");
        cp.add(u);
        u.setBounds(30,30,80,25);
        JTextField user = new JTextField();  
        user.setBounds(110,30,150,25);    
        cp.add(user);

        JLabel p = new JLabel("PASSWORD : ");
        cp.add(p);
        p.setBounds(30,65,80,25);
        JPasswordField pass = new JPasswordField();
        pass.setBounds(110,65,150,25);
        cp.add(pass);

        JButton b = new JButton("Login");
        b.setBounds(120,150,100,30);
        cp.add(b);

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
