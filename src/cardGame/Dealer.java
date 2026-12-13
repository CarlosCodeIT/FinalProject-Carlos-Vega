/*
 * Name: Carlos Vega
 * Date: 12/07/26
 * Program: BlackJack Card Game
 * Purpose: Represents the dealer in the game and defines the dealer's behavior by
 *          inheriting the players functions and adding the behavior of when the dealer should hit.
 */

package cardGame;

public class Dealer extends Player {
	
	public Dealer() {
		super("Dealer");
	}
	
	public boolean shouldHit() {
		return getHandValue() < 17;
	}

}
