package JPotD.dec1.src.reverser;
import reverser.Reverser;

import java.util.Scanner;
public class reverse {
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        Reverser r = new Reverser();

        System.out.println("Enter some text: ");
        String str =  s.nextLine();

        System.out.println(r.reversed(str));

        if(r.isPalindrome(str))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not a palindrome");
        }

    }
}
