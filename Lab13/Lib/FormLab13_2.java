package Lib;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class FormLab13_2 extends JFrame {
    public FormLab13_2() 
    {
        setTitle("Animation");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new DrawAnimation());
        setVisible(true);
    }

    class DrawAnimation extends JPanel implements ActionListener 
    {
        private int radius = 100;
        private int angle = 0;
        private boolean shrinking = true;
        private Timer timer;

        public DrawAnimation() 
        {
            timer = new Timer(50, this);
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) 
        {
            super.paintComponent(g);
            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            // วาดวงกลมที่มีขนาดเปลี่ยนแปลง
            g.setColor(Color.BLACK);
            g.drawOval(centerX - radius / 2, centerY - radius / 2, radius, radius);

            // วาดรูปแบบหมุน
            for (int i = 0; i < 8; i++) 
            {
                g.fillArc(centerX - radius / 2, centerY - radius / 2, radius, radius, angle + (i * 45), 22);
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) 
        {
            // ปรับขนาดวงกลม
            if (shrinking) 
            {
                radius -= 5;
                if (radius <= 0)
                    shrinking = false;
            } 
            else 
            {
                radius += 5;
                if (radius >= 100)
                    shrinking = true;
            }

            // หมุนภาพ
            angle += 2;
            repaint();
        }
    }
}