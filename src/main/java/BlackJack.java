
import java.util.Scanner;

public class BlackJack {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to BlackJack");
        System.out.println("Enter number of players:");
        int numPlayers = scanner.nextInt();
        scanner.nextLine();

        Deck deck = new Deck();
        deck.shuffle();
        Hand hand1 = new Hand();
// deal 5 cards
        for(int i = 0; i < 5; i++) {
            Card card = deck.deal();
            hand1.Deal(card);
        }
        int handValue = hand1.getValue();
        System.out.println("This hand is worth " + handValue);
    scanner.close();
    }
}

