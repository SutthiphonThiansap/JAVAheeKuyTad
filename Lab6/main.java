import java.util.InputMismatchException;
import java.util.Scanner;
import Lib.Data;
import java.lang.NumberFormatException;

public class main {

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        Data a = new Data();
        a.printmenu();
        int n = 0;

        while (n == 0)
        {
            try 
            {
                System.out.println(" ");
                System.out.print("Select ----> ");
                int number = input.nextInt(); 
                switch (number) 
                {
                    case 1 : a.addback();
                        break;
                    case 2 : a.addIndex(); 
                        break;
                    case 3 : a.edittext();
                        break;
                    case 4 : a.removeindex();
                        break;
                    case 5 : a.removevalue();
                        break;
                    case 6 : a.exit(); n = 1;
                        break;
                    default : a.wrong();
                }
                number = n;
            }
            catch (Exception e) 
            {
                System.out.println(e);
                a.printArr();
            }
        }
    }
}