package Lib;
import java.awt.*;
import javax.swing.*;

public class FormLab13_1 extends JFrame {
    public FormLab13_1() 
    {
        setTitle("Smiling Man");
        setSize(350, 420); // ปรับขนาดหน้าต่างให้พอดี
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new DrawFace());
        setVisible(true);
    }

    class DrawFace extends JPanel 
    {
        @Override
        protected void paintComponent(Graphics g) 
        {
            super.paintComponent(g);

            // ตั้งค่าสีพื้นหลัง
            setBackground(Color.WHITE);

            // วาดข้อความ
            g.setFont(new Font("Tahoma", Font.BOLD, 20));
            g.drawString("Just Keep Smiling", 80, 40);

            // วาดใบหน้า
            g.setColor(Color.BLACK);
            g.drawOval(75, 60, 190, 190);

            // วาดดวงตา
            g.fillOval(130, 110, 30, 30); // ตาซ้าย
            g.fillOval(170, 110, 30, 30); // ตาขวา

            // วาดปาก
            g.drawArc(120, 170, 100, 40, 0, -180);

            // วาดโบว์
            int[] xLeft = { 100, 180, 100 };
            int[] yLeft = { 270, 250, 230 };

            int[] xRight = { 170, 250, 250 };
            int[] yRight = { 250, 230, 270 };

            g.fillPolygon(xLeft, yLeft, 3); // สามเหลี่ยมซ้าย
            g.fillPolygon(xRight, yRight, 3); // สามเหลี่ยมขวา
        }
    }
}
