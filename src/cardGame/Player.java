/*
 * Name: Carlos Vega
 * Date: 12/07/26
 * Program: BlackJack Card Game
 * Purpose: Represent a player in the game and manage the cards in their hand
 *          by storing information about the player and the cards they currently hold.
 */

package cardGame;

import java.util.ArrayList;

public class Player {
	
	protected String name;
	protected ArrayList<Card> hand;
	
	public Player(String name) {
		this.name = name;
		hand = new ArrayList<>();
	}
	
	public void addCard(Card card) {
		hand.add(card);
	}
	
	public ArrayList<Card> getHand() {
		return hand;
	}
	
	public void showHand() {
		
		System.out.println(name + "'s Hand:");
		
		for (Card card : hand) {
			System.out.println(card);
		}
	}
	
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
	
	public boolean isBusted() {
		return getHandValue() > 21;
	}

}
