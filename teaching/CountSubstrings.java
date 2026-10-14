


public class CountSubstrings {
    public static void main(String[] args) {
        String sentence = "This is a test. Is this easy? It is.";
        String target = "Is";
        int count = 0;
        int index = sentence.indexOf(target); // Find first occurrence

        while (index != -1) { // Loop while "is" is found
            count++;
            index = sentence.indexOf(target, index + 1); // Find next occurrence
        }

        System.out.println("The substring '" + target + "' appears " + count + " times.");
    }
}
