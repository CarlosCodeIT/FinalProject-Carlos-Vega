package cardGame;

import java.util.Scanner;
import java.util.Stack;

public class BlackjackGame {
	
	private static Stack<Card> discardPile = new Stack <>();
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		Deck deck = new Deck();
		deck.shuffle();
		
		Player player = new Player("Player");
		Dealer dealer = new Dealer();
		
		player.addCard(deck.dealCard());
		player.addCard(deck.dealCard());
		
		dealer.addCard(deck.dealCard());
		dealer.addCard(deck.dealCard());
		
		System.out.println();
		player.showHand();
		
		System.out.println("\nPlayer Total; " + player.getHandValue());
		
		while (!player.isBusted()) {
			
			System.out.println("\nHit or Stand?");
			String choice = input.nextLine();
			
			if (choice.equalsIgnoreCase("hit")) {
				
				Card newCard = deck.dealCard();
				
				player.addCard(newCard);
				
				System.out.println("You drew; " + newCard);
				
				System.out.println("Total; " + player.getHandValue());
			}
			else {
				break;
			}
		}
	}

}
