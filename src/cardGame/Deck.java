/*
 * Name: Carlos Vega
 * Date: 12/07/26
 * Program: BlackJack Card Game
 * Purpose: Represent and manage a deck of cards by creating, storing, and managing the collection 
 * of cards used in the game.
 */

package cardGame;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Deck {
	
	private ArrayList<Card> deckOfCards;
	
	public Deck() {
		
		deckOfCards = new ArrayList<>();
		
		try {
			
			Scanner input = new Scanner(new File("cards.txt"));
			
			while (input.hasNext()) {
				
				String[] fields = input.nextLine().split(",");
				
				Card card = new Card(fields[0].trim(), fields[1].trim(), Integer.parseInt(fields[2].trim()), fields[3].trim());
				
				deckOfCards.add(card);
			}
			
			input.close();
			
		} catch (FileNotFoundException e) {
			System.out.println("Could not find cards.txt");
		}
	}
	
	public void shuffle() {
		Collections.shuffle(deckOfCards);
	}
	
	public Card dealCard() {
		
		if(deckOfCards.isEmpty()) {
			return null;
		}
		
		return deckOfCards.remove(0);
	}
	
	public int cardsRemaining() {
		return deckOfCards.size();
	}

}
