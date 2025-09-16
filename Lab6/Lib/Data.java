package Lib;
import java.util.ArrayList;
import java.util.Scanner;

public class Data 
{
    private ArrayList<String> resuit;
    Scanner input;
    public Data() 
    {
        resuit = new ArrayList<>();
        input = new Scanner(System.in);

    }
    
    public void printmenu()
    {
        System.out.println("=====MENU=====");
        System.out.println("1) Add Text to back");
        System.out.println("2) Add Text in index");
        System.out.println("3) Edit Text");
        System.out.println("4) Remove Text by index");
        System.out.println("5) Remove Text by value");
        System.out.println("6) Exit");
    }

    public void addback()
    {
        System.out.println("==Add Text to back==");
        System.out.print("Input text :  ");
        String output = input.nextLine();
        resuit.add(output);
        printArr();
    }

    public void printArr()
    {
        System.out.print("Data = ");
        for(String output : resuit)
        {
            System.out.print(output + " ");
        }
        System.out.print("\n");
    }

    public void addIndex() throws NumberFormatException
    {
        System.out.println("==Add Text to index==");
        System.out.print("Input index :  ");
        int i = input.nextInt();
        input.nextLine();
        System.out.print("Input text :  ");
        String output = input.nextLine();
        resuit.add(i,output);
        printArr();
    }
    
    public void edittext()
    {
        System.out.println("==Edit text==");
        System.out.print("Input index :  ");
        int i = input.nextInt();
        input.nextLine();
        System.out.print("Input text :  ");
        String output = input.nextLine();
        resuit.set(i,output);
        printArr();
    }

    public void removeindex()
    {
        System.out.println("==Add Text to index==");
        System.out.print("Input index :  ");
        int i = input.nextInt();
        input.nextLine();
        resuit.remove(i);
        printArr();
    }

    public void removevalue()
    {
        System.out.println("==Add Text to value==");
        System.out.print("Input text :  ");
        String output = input.nextLine();
        resuit.remove(String.valueOf(output));
        printArr();
    }

    public void exit()
    {
        System.out.println("Bye!!!");
    }

    public void wrong()
    {
        System.out.println("Wrong input!!!");
    }
}
