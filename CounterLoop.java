import java.util.Scanner;
public class CounterLoop{
    public static void main(String[]args){
        Scanner keyboard = new Scanner (System.in);

    System.out.print("Enter a number: ");
    int n = keyboard.nextInt();
        int number = n*10;

        while(number >= n)
        {
            System.out.println(number);
            number -= n;
        }
    }
}