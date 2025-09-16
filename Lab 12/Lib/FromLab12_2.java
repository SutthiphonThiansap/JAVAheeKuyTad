package Lib;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FromLab12_2 extends JFrame 
{
    Container cp;
    JButton allBT[];
    JLabel L;
    int blackCount = 0;

    public FromLab12_2() 
    {
        Initial();
        setComponent();
        addListeners();
        Finally();
    }

    public void Initial() 
    {
        cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        allBT = new JButton[400];
    }

    public void setComponent() 
    {
        JPanel p = new JPanel();
        p.setLayout(new GridLayout(20, 20));
        for (int i = 0; i < 400; i++) 
        {
            allBT[i] = new JButton();
            allBT[i].setBackground(Color.white);
            allBT[i].setPreferredSize(new Dimension(20, 20));
            p.add(allBT[i]);
        }

        L = new JLabel("0");
        L.setPreferredSize(new Dimension(200, 40));
        L.setFont(new Font("Times New Roman", Font.BOLD, 20));
        L.setHorizontalAlignment(JLabel.CENTER);

        cp.add(L, BorderLayout.NORTH);
        cp.add(p, BorderLayout.CENTER);
    }

    public void addListeners() 
    {
        for (JButton btn : allBT) 
        {
            btn.addMouseListener(new MouseAdapter() 
            {
                boolean isBlack = false;

                @Override
                public void mouseEntered(MouseEvent e) 
                {
                    if (!isBlack) 
                    {
                        btn.setBackground(Color.red);
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) 
                {
                    if (!isBlack) 
                    {
                        btn.setBackground(Color.white);
                    }
                }

                @Override
                public void mouseClicked(MouseEvent e) 
                {
                    if (e.getButton() == MouseEvent.BUTTON1) 
                    { // Left click
                        if (isBlack) 
                        {
                            btn.setBackground(Color.white);
                            blackCount--;
                        } 
                        else 
                        {
                            btn.setBackground(Color.red);
                            blackCount++;
                        }
                        isBlack = !isBlack;
                        L.setText(String.valueOf(blackCount));
                    }
                }
            });
        }
    }
    public void Finally() 
    {
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
