/*
 * Name: Carlos Vega
 * Date: 12/07/26
 * Program: BlackJack Card Game
 * Class: Card
 * Purpose: Defines Card objects, including suit, name, picture,
 *          and provides behavior such as determining whether a card is a face card.
 */

package cardGame;

import java.util.Objects;

public class Card {

	private String cardSuit;
	private String cardName;
	private int cardValue;
	private String cardPicture;


	//constructor
	public Card(String cardSuit, String cardName, int cardValue, String cardPicture) {
		super();
		this.cardSuit = cardSuit;
		this.cardName = cardName;
		this.cardValue = cardValue;
		this.cardPicture = cardPicture;
	}

	//setters and getters

	public String getCardSuit() {
		return cardSuit;
	}

	public void setCardSuit(String cardSuit) {
		this.cardSuit = cardSuit;
	}

	public String getCardName() {
		return cardName;
	}

	public void setCardName(String cardName) {
		this.cardName = cardName;
	}

	public int getCardValue() {
		return cardValue;
	}

	public void setCardValue(int cardValue) {
		this.cardValue = cardValue;
	}

	public String getCardPicture() {
		return cardPicture;
	}

	public void setCardPicture(String cardPicture) {
		this.cardPicture = cardPicture;
	}

	// Returns true if this card is a face card (Jack, Queen, or King)
	public boolean isFaceCard() {
		return cardName.equalsIgnoreCase("Jack") || 
				cardName.equalsIgnoreCase("Queen") ||
				cardName.equalsIgnoreCase("King");
	}
	// Determines whether the card is an Ace
	public boolean isAce() {
		return cardName.equalsIgnoreCase("Ace");	
		}

	@Override
	public String toString() {
		return cardName + " of " + cardSuit;


	}


	@Override
	public int hashCode() {
		return Objects.hash(cardSuit, cardName, cardValue, cardPicture);
	}


	@Override

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		
		Card other = (Card) obj;
		return Objects.equals(cardSuit, other.cardSuit) && Objects.equals(cardName, other.cardName)
				&& cardValue == other.cardValue;
	}





}
