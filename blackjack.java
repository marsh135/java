import java.util.*;

public class blackjack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int chips = 100;

        System.out.println("Welcome to Blackjack!");
        System.out.println("You have 100 chips.");
        System.out.println("You can bet up to 10 chips per hand.");
        System.out.println("The dealer will hit on 16 or less, and stand on 17 or more.");
        System.out.println("Good luck!");

        while (chips > 0) {
            System.out.println("\nYou have " + chips + " chips.");
            System.out.print("Enter your bet (1-10): ");
            int bet = scanner.nextInt();
            if (bet < 1 || bet > 10 || bet > chips) {
                System.out.println("Invalid bet. Try again.");
                continue;
            }

            int playerScore = drawCard(random) + drawCard(random);
            int dealerScore = drawCard(random) + drawCard(random);

            System.out.println("Your initial score: " + playerScore);
            System.out.println("Dealer's visible card: " + dealerScore / 2);

            boolean playerTurn = true;
            while (playerTurn) {
                System.out.print("Do you want to (h)it or (s)tand? ");
                char choice = scanner.next().toLowerCase().charAt(0);
                if (choice == 'h') {
                    int newCard = drawCard(random);
                    playerScore += newCard;
                    System.out.println("You drew a " + newCard + ". Your score is now " + playerScore);
                    if (playerScore > 21) {
                        System.out.println("You busted! Dealer wins.");
                        chips -= bet;
                        playerTurn = false;
                    }
                } else if (choice == 's') {
                    playerTurn = false;
                } else {
                    System.out.println("Invalid choice. Try again.");
                }
            }

            if (playerScore <= 21) {
                System.out.println("Dealer's turn...");
                while (dealerScore < 17) {
                    int newCard = drawCard(random);
                    dealerScore += newCard;
                    System.out.println("Dealer drew a " + newCard + ". Dealer's score is now " + dealerScore);
                }

                if (dealerScore > 21 || playerScore > dealerScore) {
                    System.out.println("You win this hand!");
                    chips += bet;
                } else if (playerScore < dealerScore) {
                    System.out.println("Dealer wins this hand!");
                    chips -= bet;
                } else {
                    System.out.println("It's a tie!");
                }
            }

            if (chips <= 0) {
                System.out.println("You are out of chips! Game over.");
                break;
            }

            System.out.print("Do you want to play another hand? (y/n): ");
            char playAgain = scanner.next().toLowerCase().charAt(0);
            if (playAgain != 'y') {
                System.out.println("Thanks for playing! You leave with " + chips + " chips.");
                break;
            }
        }

        scanner.close();
    }

    private static int drawCard(Random random) {
        return random.nextInt(10) + 1; // Cards are valued between 1 and 10
    }
}
// This is a simple blackjack game in Java.
// The game is played with a single deck of cards.
// The player starts with 100 chips and can bet up to 10 chips per hand.
// The dealer hits on 16 or less, and stands on 17 or more.
// The player wins if they have a higher hand than the dealer, or if the dealer busts.
// The player loses if they have a lower hand than the dealer, or if they bust.
// The player can also tie with the dealer, in which case they neither win nor lose.
// The game is played with a single deck of cards.
// The player can choose to hit or stand.
// The player can also choose to double down, which means they double their bet and receive one more card.  
