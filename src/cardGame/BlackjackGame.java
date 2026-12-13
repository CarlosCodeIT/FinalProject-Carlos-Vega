/*
 * Name: Carlos Vega
 * Date: 12/07/26
 * Program: BlackJack Card Game
 * Purpose: Serves as the main driver, controls the flow of the game by creating deck, dealing cards,
 *          managing player and dealer turns, determining the winner, and tracking discarded cards.
 */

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
		
		System.out.println("\nPlayer Total: " + player.getHandValue());
		
		while (!player.isBusted()) {
			
			System.out.println("\nHit or Stand?");
			String choice = input.nextLine();
			
			if (choice.equalsIgnoreCase("hit")) {
				
				Card newCard = deck.dealCard();
				
				player.addCard(newCard);
				
				System.out.println("You drew: " + newCard);
				
				System.out.println("Total: " + player.getHandValue());
			}
			else {
				break;
			}
		}
		
		if (player.isBusted()) {
			
			System.out.println("Bust! Dealer wins.");
			
			input.close();
			return;
		}
		
		while (dealer.shouldHit()) {
			
			Card drawnCard = deck.dealCard();
			
			dealer.addCard(drawnCard);
		}
		
		System.out.println("\nDealer's Hand:");
		dealer.showHand();
		
		System.out.println("Dealer Total: " + dealer.getHandValue());
		
		System.out.println("\nFinal Results");
		
		System.out.println("Player:" + player.getHandValue());
		
		System.out.println("Dealer: " + dealer.getHandValue());
		
		if (dealer.isBusted()) {
			
			System.out.println("Dealer busts! You win!");
		}
		else if (player.getHandValue() > dealer.getHandValue()) {
			
			System.out.println("Player wins!");
		}
        else if (player.getHandValue() < dealer.getHandValue()) {
			
			System.out.println("Dealer wins!");
		}
        else {
        	
        	System.out.println("Push (Tie)");
        }
		
		for (Card card : player.getHand()) {
			discardPile.push(card);
		}
		
		for (Card card : dealer.getHand()) {
			discardPile.push(card);
		}
		
		System.out.println("\nDiscard pile size: " + discardPile.size());
		
		input.close();
	}

}
