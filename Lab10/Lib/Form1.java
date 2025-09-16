package Lib;
import javax.swing.*;
import java.awt.*;

public class Form1{
    private JFrame frame; // ตัวแปร JFrame
    public Form1() {
        // 1. สร้าง JFrame
        frame = new JFrame("Checkers");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setIconImage(new ImageIcon("logo.png").getImage()); // set Icon
        // 2. สร้างตาราง
        JPanel boardPanel = new JPanel(new GridLayout(8, 8));
        for (int i = 0; i < 64; i++) 
        {
            JPanel cell = new JPanel();
            cell.setBackground((i / 8 + i) % 2 == 0 ? Color.WHITE : Color.BLACK);
            boardPanel.add(cell);
        }
        // 3. สร้าง JPanel สำหรับ Game Panel (ใช้ GridBagLayout)
        JPanel controlPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; // ให้ขยายตามแนวนอน
        gbc.insets = new Insets(10, 10, 10, 10); // ระยะห่างระหว่างองค์ประกอบ
        // เพิ่ม Label "Game Panel."
        JLabel gameLabel = new JLabel("Game Panel.");
        gbc.gridx = 0;
        gbc.gridy = 0;
        controlPanel.add(gameLabel, gbc);
        // เพิ่ม Label แสดงเวลา
        JLabel timerLabel = new JLabel("Time Passed: 00:00");
        gbc.gridy = 1;
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        controlPanel.add(timerLabel, gbc);
        // เพิ่มปุ่ม START
        JButton startButton = new JButton("START");
        gbc.gridy = 2;
        startButton.setPreferredSize(new Dimension(100, 40));
        controlPanel.add(startButton, gbc);
        // 4. เพิ่ม JPanel เข้าไปใน JFrame
        frame.add(boardPanel, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.EAST);
        // 5. ตั้งค่าหน้าต่าง JFrame
        frame.setSize(500, 500);
        frame.setVisible(true);
    }

}



