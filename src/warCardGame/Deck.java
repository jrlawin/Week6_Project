package warCardGame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

	private List<Card> cards;

	public Deck() {
		cards = new ArrayList<>();
		String[] suits = { "Hearts", "Diamonds", "Clubs", "Spades" };
		String[] ranks = { "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen",
				"King", "Ace" };

		// Nested for loop to increment ranks and suits to add 52 cards to Card
		for (String suit : suits) {
			for (int i = 0; i < ranks.length; i++) {
				int value = i + 2;
				String name = ranks[i] + " of " + suit;
				cards.add(new Card(value, name));
			}
		}
	}

	// Using Collections.shuffle to shuffle the cards List
	public void shuffle() {
		Collections.shuffle(cards);
	}

	// Draw removes the top card from the cards list and returns the card
	public Card draw() {
		// checking if deck is empty
		if (cards.isEmpty()) {
			return null;
		}
		return cards.remove(0);
	}

}
