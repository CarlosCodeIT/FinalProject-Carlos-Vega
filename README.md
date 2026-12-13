Title: Blackjack Game

Description: This project is a console-based Blackjack game. The program simulates a real Blackjack game between a player and a dealer,
utilizing object-oriented programming principles,data structures, and algorithms for card management, score calculation, and dealer decision making.

How to run the program: RUN program-> Look at given cards-> Hit or Stand with goal being to get close to or reach 21-> 
Once desired amount is reached->Type Stand-> Game shows if the dealer or player wins-> Choice to play another round!.

Features: Randomly shuffles the deck before each game. Automatically calculates hand values using Blackjack rules. Supports Ace value adjustment(1 or 11 when beneficial).
Includes dealer AI to follow casino rules. Tracks used cards in a discard pile. Allows the user to play multiple rounds without restarting the program. 
Uses object oriented programming including encapsulation, inheritance, and method overriding.

Data Structures: In Deck.java, there is a ArrayList that is used to store and shuffle the deck. In Player.java, there is a LinkedList used to store a player’s hand. 
In BlackjackGame.java, there is a Stack used for managing the discard pile.

Algorithms: In Deck.java, there is a shuffle algorithm used to randomly rearrange the deck before the game starts. 
In Player.java, there is the Blackjack algorithm used for hand value calculation and Ace conversion. 
In Dealer.java, there is the Dealer AI algorithm following casino rules, meaning the dealer must hit until reaching 17.
