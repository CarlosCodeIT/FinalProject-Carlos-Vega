/*
 * Name: Carlos Vega
 * Date: 12/07/26
 * Program: BlackJack Card Game
 * Class: Player
 * Purpose: Represent a player in the game and manage the cards in their hand
 *          by storing information about the player and the cards they currently hold.
 */

package cardGame;

import java.util.LinkedList;

public class Player {
	
	protected String name;
	
	// Data Structure (LinkedList)
	protected LinkedList<Card> hand;
	
	public Player(String name) {
		this.name = name;
		hand = new LinkedList<>();
	}
	
	//Adds a card to the player's hand
	
	public void addCard(Card card) {
		hand.add(card);
	}
	
	public LinkedList<Card> getHand() {
		return hand;
	}
	
	//Displays every card currently in the player's hand
	
	public void showHand() {
		
		System.out.println(name + "'s Hand:");
		
		for (Card card : hand) {
			System.out.println(card);
		}
	}
	
	//Scoring Algorithm, Calculates total hand value
	//Ace Handling Algorithm, Every Ace counts as 1-> if possible Aces are converted to 11 without busting
	
	public int getHandValue() {
		
		int total = 0;
		int aceCount = 0;
		
		for(Card card : hand) {
			
			total += card.getCardValue();
			
			if (card.isAce()) {
				aceCount++;
			}
		}
		
		while (aceCount > 0 && total + 10 <= 21) {
			total += 10;
			aceCount--;
		}
		
		return total;
	}
	
	//Determines whether the player has exceeded 21
	
	public boolean isBusted() {
		return getHandValue() > 21;
	}

}
