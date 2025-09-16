package Lib;
import java.awt.*;
import javax.swing.*;


public class Form2 
{
    public Form2()
    {
        JFrame f = new JFrame("Login");
        Container cp = f.getContentPane();
        
        JLabel n = new JLabel("Name : ");
        n.setBounds(65,30,80,25);
        cp.add(n);
        JTextField name = new JTextField();
        name.setBounds(120,30,150,25);
        cp.add(name);

        JLabel c = new JLabel("Car License : ");
        c.setBounds(30,60,80,25);
        cp.add(c);
        JTextField car = new JTextField();
        car.setBounds(120,60,150,25);
        cp.add(car);

        JLabel p = new JLabel("Province : ");
        p.setBounds(45,90,80,25);
        cp.add(p);
        JComboBox province = new JComboBox<>();
        province.setBounds(120,90,150,25);
        cp.add(province);

        JLabel t = new JLabel("Car type : ");
        cp.add(t);
        t.setBounds(45,120,80,25);
        JRadioButton rb1 = new JRadioButton("Car",true);
        rb1.setBounds(120,125,100,25);
        cp.add(rb1);
        JRadioButton rb2 = new JRadioButton("Bike",false);
        rb2.setBounds(200,125,100,25);
        cp.add(rb2);
        ButtonGroup group = new ButtonGroup();
        group.add(rb2); group.add(rb1);

        JButton login = new JButton("LOGIN");
        login.setBounds(120, 150, 100, 30);
        cp.add(login);

        /*JLabel t = new JLabel("Car Type : ");
        t.setBounds(45,120,80,25);
        cp.add(t);
        JRadioButton rb1 = new JRadioButton("Car",true);
        rb1.setBounds(120,125,25,25);
        cp.add(rb1);
        JRadioButton rb2 = new JRadioButton("Bike",true);
        rb1.setBounds(150,125,25,25);
        cp.add(rb2);
        ButtonGroup group = new ButtonGroup();
        group.add(rb2); group.add(rb1);*/

        

        f.setLocationRelativeTo(null);
        f.setLayout(null);
        f.setSize(400,300);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
