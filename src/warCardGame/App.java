package warCardGame;

public class App {

	public static void main(String[] args) {
		
		// Instantiate a Deck and two Players
		Deck deck = new Deck();
		Player player1 = new Player ("Player 1");
		Player player2 = new Player ("Player 2");
		
		// Shuffle deck
		deck.shuffle();
		
		// Deal - Alternate between players dealing the deck of 52 cards
		for (int i = 0; i < 52; i ++) {
			if (i % 2 == 0 ) {
				player1.draw(deck);
			} else {
				player2.draw(deck);
			}
		}
		
		System.out.println("Let's play WAR!");
		System.out.println("-------------------\n");
		
		// Play 26 rounds - Each Player flips a card
		for (int i = 0; i < 26; i ++) {
			Card card1 = player1.flip();
			Card card2 = player2.flip();
			
			System.out.println("Round " + (i + 1) + ": ");
			System.out.print(player1.getName() + "'s card is " + card1.getName());
			System.out.println(" versus " + player2.getName() + "'s card, " + card2.getName());
			
			if(card1.getValue() > card2.getValue() ) {
				player1.incrementScore();
				System.out.println(player1.getName() + " gets a point!" );
			} else if (card1.getValue() < card2.getValue()) {
				player2.incrementScore();
				System.out.println(player2.getName() + " gets a point!" );
			} else {
				System.out.println("It's a tie! No points awarded to either player.");				
			}
		}
		
		// Print final scores
		System.out.println("----------------------");
		System.out.println("The game has ended. The final score: ");
		System.out.println(player1.getName() + " has " + player1.getScore() + " points.");
		System.out.println(player2.getName() + " has " + player2.getScore() + " points.");
		
		// Determine winner
		if(player1.getScore() > player2.getScore()) {
			System.out.println(player1.getName() + " WINS!");
		} else if(player1.getScore() < player2.getScore()) {
			System.out.println(player2.getName() + " WINS!");
		} else {
			System.out.println("The game ended in a tie!");
		}		

	}

}
