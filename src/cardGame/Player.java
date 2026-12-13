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

}
