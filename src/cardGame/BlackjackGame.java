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
		
		boolean playAgain = true;
		
		//Main game loop, continues running until the player chooses N
		while(playAgain) {
			
			// Clear discard pile for the new round
			discardPile.clear();
			
			// Create and shuffle a new deck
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
			
			System.out.println("\n==============================");
            System.out.println("      NEW BLACKJACK ROUND");
            System.out.println("==============================");
            
            // Displays player's hand and value
    		player.showHand();
    		
    		System.out.println("\nPlayer Total: " + player.getHandValue());
    		
    		// while player's turn, continue to ask the player to hit or stand
    		while (!player.isBusted()) {
    			
    			System.out.println("\nHit or Stand?");
    			String choice = input.nextLine();
    			
    			if (choice.equalsIgnoreCase("hit")) {
    				
    				Card newCard = deck.dealCard();
    				
    				player.addCard(newCard);
    				
    				System.out.println("You drew: " + newCard);
    				
    				System.out.println("Total: " + player.getHandValue());
    			}
    			else if (choice.equalsIgnoreCase("stand")) {
    				
    				break;
    			}
    			else {
    				
    				System.out.println("Please enter Hit or Stand.");
    				
    			}
    		}
    		
    		// Check if player busts
    		if (player.isBusted()) {
    			
    			System.out.println("\nBust! Dealer wins.");
    			
    			// Move all cards into the discard pile
    			for (Card card : player.getHand()) {
    				discardPile.push(card);
    			}
    			
    			for (Card card : dealer.getHand()) {
    				discardPile.push(card);
    			}
    			
    			System.out.println("\nDiscard pile size: " + discardPile.size());
    			
    			System.out.print("\nPlay another round? (Y/N): ");
    			
    			String answer = input.nextLine();
    			
    			if(!answer.equalsIgnoreCase("Y")) {
    				playAgain = false;
    			}
    			
    			continue;
    			
    		}
    		
    		//While dealer's turn, dealer continues drawing cards until reaching 17
    		while (dealer.shouldHit()) {
    			
    			Card drawnCard = deck.dealCard();
    			
    			dealer.addCard(drawnCard);
    		}
    		
    		// Show dealer's final hand
    		System.out.println("\nDealer's Hand:");
    		dealer.showHand();
    		
    		System.out.println("\nDealer Total: " + dealer.getHandValue());
    		
    		// Determines the Winner
    		System.out.println("\n===== FINAL RESULTS =====");
    		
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
    		
    		// move all cards played during the round into the discard pile
			for (Card card : player.getHand()) {
				discardPile.push(card);
			}
			
			for (Card card : dealer.getHand()) {
				discardPile.push(card);
			}
			
			System.out.println("\nDiscard pile size: " + discardPile.size());
			
			System.out.print("\nPlay another round? (Y/N): ");
			
			String answer = input.nextLine();
			
			if(!answer.equalsIgnoreCase("Y")) {
				playAgain = false;
			}
		}
		
		System.out.println("\nThanks for playing Blackjack!");
		
		input.close();
	}

}
