import java.util.Scanner;
public class CoinRunner {
    public static void main (String[] args){
        coins c =  new coins();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the change without a decimal point. ");
        System.out.println("For example, for $3.87, enter '87'");
        int change = scanner.nextInt();
        c.calculate(change);
        System.out.println(c);
        scanner.close();


    }
}
