package Lib;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FromLab12_1 extends JFrame
{
    Container cp;
    JLabel name, id;
    JTextField t1, t2;
    JButton b1, b2;
    public FromLab12_1() 
    {
        Initial();
        setComponent();
        setEvent(); // เพิ่ม event handler
        Finally();
    }

    public void Initial() 
    {
        cp = this.getContentPane();
        cp.setLayout(null);
    }

    public void setComponent() 
    {
        id = new JLabel("ID : "); id.setBounds(32, 10, 60, 25); cp.add(id);
        name = new JLabel("Name : "); name.setBounds(10, 40, 60, 25); cp.add(name);
        t1 = new JTextField(20); t1.setBounds(60, 10, 120, 25); cp.add(t1);
        t2 = new JTextField(20); t2.setBounds(60, 40, 180, 25); cp.add(t2);
        b1 = new JButton("Add"); b1.setBounds(30, 80, 70, 25); cp.add(b1);
        b2 = new JButton("Clear"); b2.setBounds(120, 80, 70, 25); cp.add(b2);
    }

    public void setEvent() 
    {
        // ตรวจสอบให้พิมพ์เฉพาะตัวเลขในช่อง ID
        t1.addKeyListener(new KeyAdapter() 
        
        {
            public void keyTyped(KeyEvent e) 
            {
                if (!Character.isDigit(e.getKeyChar())) 
                {
                    e.consume(); // ป้องกันไม่ให้พิมพ์ตัวอักษร
                }
            }
            public void keyReleased(KeyEvent e) 
            {
                t1.setText(t1.getText().replace(" ", "")); // ลบช่องว่างออก
            }
        });

        // ตรวจสอบให้พิมพ์เฉพาะตัวอักษรในช่อง Name
        t2.addKeyListener(new KeyAdapter() 
        {
            public void keyTyped(KeyEvent e) 
            {
                if (!Character.isAlphabetic(e.getKeyChar()) && e.getKeyChar() != ' ') 
                {
                    e.consume(); // ป้องกันไม่ให้พิมพ์ตัวเลข
                }
            }

            public void keyReleased(KeyEvent e) {
                t2.setText(t2.getText().replaceAll(" [0-9]", "")); // ลบช่องว่างออก
            }
        });

        // ปุ่ม Add - แสดงข้อมูลที่ป้อน
        b1.addActionListener(e -> {
            String idText = t1.getText().trim();
            String nameText = t2.getText().trim();

            if (idText.isEmpty() || nameText.isEmpty()) 
            {
                JOptionPane.showMessageDialog(null, "กรุณากรอกข้อมูลให้ครบถ้วน", "ข้อผิดพลาด",
                        JOptionPane.ERROR_MESSAGE);
            } 
            else 
            {
                JOptionPane.showMessageDialog(null, "ID: " + idText + "\nName: " + nameText, "ข้อมูลที่บันทึก",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // ปุ่ม Clear - เคลียร์ช่องป้อนข้อมูล
        b2.addActionListener(e -> {
            t1.setText("");
            t2.setText("");
        });
    }

    public void Finally() 
    {
        this.setSize(270, 160);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
