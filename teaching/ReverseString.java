


public class ReverseString {
    public static void main(String[] args) {
        String word = "hello";
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.substring(i, i + 1); // Add character from end to start
        }

        System.out.println("Original: " + word);
        System.out.println("Reversed: " + reversed);
    }
}


