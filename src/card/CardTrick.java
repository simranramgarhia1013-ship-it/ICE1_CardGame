package card;

import java.util.Random;

/**
 * @author sivagamasrinivasan
 * @modifier Simranjeet Singh
 * Student Number: 991809224
 * Date Modified: May 25 2026
 */
public class CardTrick {

    public static void main(String[] args) {

        Card[] magicHand = new Card[7];

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        Random random = new Random();

        for (int i = 0; i < magicHand.length; i++) {

            Card card = new Card();

            card.setValue(random.nextInt(13) + 1);

            card.setSuit(suits[random.nextInt(4)]);

            magicHand[i] = card;

            System.out.println(card.getSuit() + " " + card.getValue());
        }

        Card luckyCard = new Card();

        luckyCard.setValue(7);

        luckyCard.setSuit("Hearts");

        boolean found = false;

        for (Card card : magicHand) {

            if (card.getValue() == luckyCard.getValue()
                    && card.getSuit().equalsIgnoreCase(luckyCard.getSuit())) {

                found = true;
            }
        }

        if (found) {

            System.out.println("You win! Lucky card found!");
        } else {

            System.out.println("Sorry, lucky card not found.");
        }
    }
}