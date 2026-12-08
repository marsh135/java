package reverser.inClass;

import java.util.Scanner;

public class B4Reverser {

    public static void main(String[] args) {
        // Ask the user for the input stream
        Scanner sc = new Scanner(System.in);
        System.out.println(">>");
        //Reverse it
        String input = sc.nextLine();
        String output = "";

        for (int i = input.length(); i > 0; i--) {
            output += input.substring(i-1, i);
        }
        System.out.println(output);

        if(input.equals(output)){
            System.out.println("IS A PALINDROME");
        }
        else{
            System.out.println("IS NOT A PALINDROME");
        }
    sc.close();
    }

    //output it


    //Palindrome?
}
