import java.util.Scanner;
public class looptwo{
    public static void main(String[]args){
        Scanner keyboard = new Scanner (System.in);

    System.out.print("Enter a number: ");
    int n = keyboard.nextInt();

    int counter = 1;
    int sum = 0;
     while(counter <= 10)
     {
            sum = sum + counter;
            counter++;

     }
     System.out.println("The final sum is: " + sum);
    }

}