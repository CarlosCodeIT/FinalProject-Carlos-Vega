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
	
	// Data Structure (Stack)
	private static Stack<Card> discardPile = new Stack <>();
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		// Creates and shuffles deck
		Deck deck = new Deck();
		deck.shuffle();
		
		// Creates player and dealer
		Player player = new Player("Player");
		Dealer dealer = new Dealer();
		
		// Deals opening cards
		player.addCard(deck.dealCard());
		player.addCard(deck.dealCard());
		
		dealer.addCard(deck.dealCard());
		dealer.addCard(deck.dealCard());
		
		// Displays player's hand and value
		System.out.println();
		player.showHand();
		
		System.out.println("\nPlayer Total: " + player.getHandValue());
		
		//while player's turn, continue to ask the player to hit or stand
		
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
		
		// Check if player busts
		if (player.isBusted()) {
			
			System.out.println("Bust! Dealer wins.");
			
			input.close();
			return;
		}
		
		//While dealer's turn, dealer continues drawing cards until reaching 17
		while (dealer.shouldHit()) {
			
			Card drawnCard = deck.dealCard();
			
			dealer.addCard(drawnCard);
		}
		
		// Show dealer's final hand
		System.out.println("\nDealer's Hand:");
		dealer.showHand();
		
		System.out.println("Dealer Total: " + dealer.getHandValue());
		
		// Determines the Winner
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
		
		// Move all cards into the discard pile after the round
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
