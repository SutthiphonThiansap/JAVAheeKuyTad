package Lib;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
public class Form1 extends JFrame implements ActionListener 
{  
    Container cp;
    JLabel name, id;
    JTextField t1, t2;
    JButton b1, b2;
    public Form1() {
        Initial();
        setComponent();
        Finally();
    }
    public void Initial() {
        cp = this.getContentPane();
        cp.setLayout(null);
    }
    public void setComponent() {
        id = new JLabel("ID : ");
        name = new JLabel("Name : ");
        t1 = new JTextField(20);
        t2 = new JTextField(20);
        b1 = new JButton("Add");
        b2 = new JButton("Clear");
        id.setBounds(32, 10, 60, 25);
        name.setBounds(10, 40, 60, 25);
        t1.setBounds(60, 10, 120, 25);
        t2.setBounds(60, 40, 180, 25);
        b1.setBounds(30, 80, 70, 25);
        b2.setBounds(120, 80, 70, 25);
        cp.add(id);
        cp.add(t1);
        cp.add(name);
        cp.add(t2);
        cp.add(b1);
        cp.add(b2);
    }
    public void Finally() {
        this.setSize(270, 160);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // ตรวจสอบว่า ID เป็นตัวเลขทั้งหมดและ Name เป็นตัวอักษรทั้งหมด
                String idText = t1.getText();
                String nameText = t2.getText();
                if (idText.isEmpty() || nameText.isEmpty()) {
                    JOptionPane.showMessageDialog(Form1.this, "Error", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (idText.chars().allMatch(Character::isDigit) && nameText.chars().allMatch(Character::isLetter)) 
                {
                    JOptionPane.showMessageDialog(Form1.this, "Complete", "Success", JOptionPane.INFORMATION_MESSAGE);
                    try 
                    {
                        FileWriter write = new FileWriter("STD.csv",true);
                        BufferedWriter wt = new BufferedWriter(write);
                        wt.write(id + "," + name + "\n");
                    } 
                    catch (Exception x) 
                    {
                        System.out.println(x);
                    }
                } 
                else 
                {
                    JOptionPane.showMessageDialog(Form1.this, "Error", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                t1.setText("");
                t2.setText("");
            }
        });
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        // ไม่จำเป็นต้องใช้เพราะไม่ได้ใช้ในโค้ดนี้
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
