package reverser;

public class Reverser {

    public String reversed(String input) {
        String output = "";
        for (int i = input.length() - 1; i >= 0; i--) {
            output += input.charAt(i);
        }
        return output;
    }

    public boolean isPalindrome(String str) {
        return str.equals(reversed(str));
    }
}
