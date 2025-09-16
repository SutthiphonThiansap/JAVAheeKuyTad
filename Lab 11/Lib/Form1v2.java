package Lib;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;
public class Form1v2 extends JFrame 
{
    //ชื่อตัวแปรแต่ละอย่าง
    Container cp;
    JLabel nameLabel, idLabel;
    JTextField t1, t2;
    JButton b1, b2;
    public Form1v2() //มีส่วนอะไรบ้าง
    {
        initialize(); //สร้างตัวแปร cp ไว้ add
        setComponent(); //สร้างสิ่งที่จะให้อยู่บน JFrame
        finalizeSetup(); //การทำงานแต่ละอย่าง
    }
    public void initialize() //สร้างตัวแปร cp ไว้ add
    {
        cp = this.getContentPane();
        cp.setLayout(null);
    }
    public void setComponent() //สร้างสิ่งที่จะให้อยู่บน JFrame
    {
        idLabel = new JLabel("ID : ");
        nameLabel = new JLabel("Name : ");
        t1 = new JTextField(20);
        t2 = new JTextField(20);
        b1 = new JButton("Add");
        b2 = new JButton("Clear");
        idLabel.setBounds(32, 10, 60, 25);
        nameLabel.setBounds(10, 40, 60, 25);
        t1.setBounds(60, 10, 120, 25);
        t2.setBounds(60, 40, 180, 25);
        b1.setBounds(30, 80, 70, 25);
        b2.setBounds(120, 80, 70, 25);
        cp.add(idLabel);
        cp.add(t1);
        cp.add(nameLabel);
        cp.add(t2);
        cp.add(b1);
        cp.add(b2);
    }
    public void finalizeSetup() //การทำงานแต่ละอย่าง
    {
        this.setSize(270, 160);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        b1.addActionListener(new ActionListener() //ปุ่ม add ทำอะไรบ้าง
        {
            public void actionPerformed(ActionEvent e) {
                String idText = t1.getText();
                String nameText = t2.getText();

                //ต้องใส่ให้ครบ ห้ามเว้นว่าง
                if (idText.isEmpty() || nameText.isEmpty()) {
                    JOptionPane.showMessageDialog(Form1v2.this, "Error: ID and Name cannot be empty", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                //ID เป็นเลข และ Name เป็นชื่อ+ช่องว่าง
                if (idText.chars().allMatch(Character::isDigit)
                        && nameText.chars().allMatch(c -> Character.isLetter(c) || c == ' ')) {
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter("STD.csv", true))) {
                        writer.write(idText + "," + nameText + "\n");
                        JOptionPane.showMessageDialog(Form1v2.this, "Complete", "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                        t1.setText("");
                        t2.setText("");
                    } 
                    catch (IOException ex) 
                    {
                        JOptionPane.showMessageDialog(Form1v2.this, "File Error", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                else 
                {
                    JOptionPane.showMessageDialog(Form1v2.this, "Error: Invalid ID or Name", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        b2.addActionListener(new ActionListener() //ปุ่ม clear ทำอะไรบ้าง
        {
            public void actionPerformed(ActionEvent e) 
            {
                t1.setText("");
                t2.setText("");
            }
        });
    }
}
