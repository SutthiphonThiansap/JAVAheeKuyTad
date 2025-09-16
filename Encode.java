import java.util.Scanner;

public class Encode {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input your number : ");
        int code = input.nextInt();
        input.close();
        System.out.print("Your Encryption Code = ");
        while (code!=0)
        {
            int late_digit = code%10;
            code = code/10;
            if(code%2 != 0)
            {
                late_digit +=1 ;
            }
            else if(code%2 == 0)
            {
                late_digit +=1 ;
            }
            System.out.print(late_digit);
        }
    }
}
