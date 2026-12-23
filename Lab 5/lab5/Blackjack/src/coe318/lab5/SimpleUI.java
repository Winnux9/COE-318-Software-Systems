package coe318.lab5;

import java.util.Scanner;

public class SimpleUI implements UserInterface {
    private BlackjackGame game;
    private Scanner user = new Scanner(System.in);

  @Override
    public void setGame(BlackjackGame game) {
        this.game = game;
    }

  @Override
    public void display() {
        //FIX THIS
        //Prints your cards and the House cards
        System.out.println("House Holds: ");
        for (int i = 0; i < game.getHouseCards().getCards().size(); i++) {
        System.out.println(game.getHouseCards().getCards().get(i).toString());
        }
        
        System.out.println("\nYou hold: ");
        for (int i = 0; i < game.getYourCards().getCards().size(); i++) {
        System.out.println(game.getYourCards().getCards().get(i).toString());
        }
        System.out.println("\n");
    }

  @Override
    public boolean hitMe() {
        //FIX THIS
        //Asks user for card. Ends if user says 'n'
        String message;
        System.out.print("Another card? ");
        message = user.nextLine();
        System.out.print("\n");
        
        if (message.equals("y")){
        return true;
        } else if (message.equals("n")){
        return false;
        }
        return false;
    }

  @Override
    public void gameOver() {
        //FIX THIS
        //Ends game. Shows all cards and calculates who won
        System.out.println("Game over");
        System.out.println("House Holds: ");
        for (int i = 0; i < game.getHouseCards().getCards().size(); i++) {
        System.out.println(game.getHouseCards().getCards().get(i).toString());
        }
        
        System.out.println("\nYou Holds: ");
        for (int i = 0; i < game.getYourCards().getCards().size(); i++) {
        System.out.println(game.getYourCards().getCards().get(i).toString());
        }
        
        System.out.println("\nYour score: " + game.score(game.getYourCards()) + "," + " House score:" + game.score(game.getHouseCards()));
        if (
        (game.score(game.getYourCards()) <= 21 && game.score(game.getHouseCards()) > 21) ||
        (game.score(game.getYourCards()) <= 21 && game.score(game.getHouseCards()) <= 21
        && game.score(game.getYourCards()) > game.score(game.getHouseCards()))
        ){
        System.out.println("You win");
        } else if (game.score(game.getYourCards()) > 21 ||
        game.score(game.getYourCards()) == game.score(game.getHouseCards()) ||
        game.score(game.getYourCards()) < game.score(game.getHouseCards())){
        System.out.println("The House wins");
        }
    }
}
