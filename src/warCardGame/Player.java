package warCardGame;

import java.util.ArrayList;
import java.util.List;

public class Player {
	
	private List<Card> hand;
	private int score;
	private String name;
	
	public Player(String name) {
		this.hand = new ArrayList<>();
		this.score = 0;
		this.name = name;
	}
	
	public void describe() {
		System.out.println("Player name: " + name);
		System.out.println("Score " + score);
		System.out.println("Cards in hand:");
		for (Card card : hand) {
			card.describe();
		}
	}
	// If hand is empty return null otherwise remove and return the top card
	public Card flip() {
		if (hand.isEmpty()) {
			return null;
		}
		return hand.remove(0);
	}
	// add the card drawn from the deck to hand
	public void draw(Deck deck) {
		Card card = deck.draw();
		if(card != null) {
			hand.add(card);
		}
	}
	// Increment the score by 1
	public void incrementScore() {
		score++;
	}

	public List<Card> getHand() {
		return hand;
	}

	public void setHand(List<Card> hand) {
		this.hand = hand;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	} 
	
	
	

}
