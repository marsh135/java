import java.util.Scanner;

public class wordle {

    
    public static void main(String[] args) {
        int attempts = new wordle().setAttempts();
        System.out.println("Welcome to Wordle!");
        System.out.println("________________________________");
        System.out.println();
        System.out.println("You have six attempts to guess the five-letter word.");

        String word = new wordle().randomWord();
        Boolean replay  = true;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your first guess: ");
        String guess =  scanner.nextLine();

        while(attempts <6 && replay ){
            if(guess.equals(word))
            {
                System.out.println("Congratulations! You've guessed the word: " + word);
                break;
            }
            else
            {
                System.out.println("Incorrect guess. Try again.");
                guess = scanner.nextLine();
                attempts++;
            }
        }
        if(attempts == 6){
            System.out.println("Sorry, you've used all your attempts. The word was: " + word);
            scanner.close();
            
        }
       


    }

    public String randomWord(){
        String[] words =  {"apple", "grape", "peach", "berry", "mango" };
        int index =  (int)(Math.random() * words.length);
        String word = words[index];
        return word;
    }

    
    public int setAttempts() {
        return 1;
    }
    
}
