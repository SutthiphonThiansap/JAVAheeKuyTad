package Lib;
import java.awt.*;
import javax.swing.*;
import java.io.*;
public class Form2
{
    public Form2()
    {
        JFrame frame = new JFrame("Vehicle registration");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        Container cp = frame.getContentPane();
        cp.setLayout(null);
        frame.setSize(600,400);

        JLabel n = new JLabel("Name : ");
        cp.add(n);
        n.setBounds(40,30,80,25);
        JTextField name = new JTextField();
        name.setBounds(110,30,200,25);
        cp.add(name);

        JLabel l = new JLabel("Car Licence : ");
        cp.add(l);
        l.setBounds(30,65,80,25);
        JTextField licence = new JTextField();
        licence.setBounds(110,65,150,25);
        cp.add(licence);

        JLabel p = new JLabel("Province : ");
        cp.add(p);
        p.setBounds(30,100,150,25);
        JComboBox<String> province = csv_to_combobox("./File/Thailand_PRV.csv",1);
        province.setSelectedItem("Bangkok");
        province.setBounds(110,100,150,25);
        cp.add(province);

        JLabel c = new JLabel("Car type : ");
        cp.add(c);
        c.setBounds(30,140,100,25);
        JRadioButton rb1 = new JRadioButton("Car",true);
        rb1.setBounds(100,140,100,25);
        cp.add(rb1);
        JRadioButton rb2 = new JRadioButton("Bike",false);
        rb2.setBounds(190,140,100,25);
        cp.add(rb2);
        ButtonGroup group = new ButtonGroup();
        group.add(rb2); group.add(rb1);
        
        JButton ok = new JButton("OK");
        ok.setBounds(120,180,100,30);
        cp.add(ok);
        frame.setVisible(true);
        
    }
    public JComboBox<String> csv_to_combobox(String path , int index)
    {
        JComboBox<String> tmp = new JComboBox<>();
        File f = null;
        FileReader fr = null;
        BufferedReader br = null;
        try 
        {
            f = new File(path);
            fr = new FileReader(f);
            br = new BufferedReader(fr);
            String s;
            br.readLine();
            while((s = br.readLine()) != null)
            {
                String arr[] = s.split(",");
                tmp.addItem(arr[index]);

            }
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        }
        finally
        {
            try 
            {
                br.close(); fr.close();
            } 
            catch (Exception e) 
            {
                System.out.println(e);
            }
        }
        return tmp;
    }
}
    