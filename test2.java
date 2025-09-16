import java.util.Scanner;

public class test2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.printf(("Input distance(km) : "));
        Float distance = input.nextFloat();
        Float fee;
        if(distance <= 4)
        {
            System.out.println("Delivery Fee = Free!!!");
        }
        else if(distance <= 10)
        {
            fee = (distance - 4)*10;
            System.out.printf("Delivery Fee = %.2f Bath\n",fee);
        }
        else if(distance > 10)
        {
            fee = ((6*10)+(distance-10)*12);
            System.out.printf("Delivery Fee = %.2f Bath \n",fee);
        }
    }
    
}