import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;
public class Main 
{

    public static void main(String[] args) throws Exception
    {
        {
            
            Scanner input = new Scanner((System.in));
            System.out.print("Please input csv filename : ");
            String filename = input.nextLine() + ".csv";
            System.out.print("Please input string : ");
            String search = input.nextLine();
            System.out.println("\n");
            FileReader fr = null;
            BufferedReader Read = null;
            try 
            {
                fr = new FileReader(filename);
                Read = new BufferedReader(fr);
                String line;
                while ((line = Read.readLine()) != null) 
                {
                    if(line.contains(search))
                    {
                        System.out.println(line);
                    }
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
                    Read.close(); fr.close();
                } 
                catch (Exception e) 
                {
                    System.out.println(e);
                }
            }
        }
    }
}