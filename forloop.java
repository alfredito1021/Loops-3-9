import java.util.Scanner;
public class forloop{
    public static void main(String[]args){
        Scanner keyboard = new Scanner (System.in);

        for(double counter = 1.0; counter <= 3; counter+= 0.10)
        {
            System.out.println(counter);
        }
    }
}