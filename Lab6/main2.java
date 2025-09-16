import java.util.Scanner;

public class main2 
{
    public static void main(String[] args) {
        System.out.print("Input number : ");
        Scanner input= new Scanner(System.in);
        int number = input.nextInt();
        int arr[][] = new int[number][];
        int nColumn = number;
        int n = 1;
        for(int i=0 ; i<arr.length; i++)
        {
            arr[i] = new int[nColumn];
            for(int j=0 ; j<nColumn ; j++)
            {
                arr[i][j] = n;
                n++;
            }
            nColumn--;
        }
        for(int[] row : arr)
        {
            for(int x : row)
            {
                System.out.print(x+" ");
            }
            System.out.print("\n");
        }
    }
}
