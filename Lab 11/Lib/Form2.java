package Lib;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Form2 extends JFrame {

    private Container cp;
    private JButton left, right, up, down, box;

    private static final int STEP = 5;
    private static final int BOX_SIZE = 50;
    private static final int WINDOW_WIDTH = 200;
    private static final int WINDOW_HEIGHT = 300;
    private static final int CONTROL_Y = 200;

    public Form2() 
    {
        initialize();
        setComponents();
        finalizeSetup();
    }

    private void initialize() 
    {
        cp = this.getContentPane();
        cp.setLayout(null);
    }

    private void setComponents() 
    {
        left = new JButton("A");
        right = new JButton("D");
        up = new JButton("W");
        down = new JButton("S");

        box = new JButton();
        box.setBackground(Color.black);
        box.setBounds(75, 100, BOX_SIZE, BOX_SIZE); cp.add(box);

        left.setBounds(25, 230, 47, 30); 
        down.setBounds(70, 230, 47, 30); 
        right.setBounds(115, 230, 47, 30); 
        up.setBounds(70, 200, 47, 30); 

        left.addActionListener(e -> moveBox(-STEP, 0)); cp.add(left);
        right.addActionListener(e -> moveBox(STEP, 0)); cp.add(right);
        up.addActionListener(e -> moveBox(0, -STEP)); cp.add(up);
        down.addActionListener(e -> moveBox(0, STEP)); cp.add(down);
    }

    private void moveBox(int dx, int dy) 
    {
        int x = box.getX() + dx;
        int y = box.getY() + dy;

        if (x < 0)
            x = 0;
        if (x > WINDOW_WIDTH - BOX_SIZE)
            x = WINDOW_WIDTH - BOX_SIZE;
        if (y < 0)
            y = 0;
        if (y + BOX_SIZE > CONTROL_Y)
            y = CONTROL_Y - BOX_SIZE;

        box.setBounds(x, y, BOX_SIZE, BOX_SIZE);
    }

    private void finalizeSetup() {
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}