package coe318.lab5;

public class Card implements Comparable {
  //Symbolic constants

  public static final int CLUB = 0;
  public static final int DIAMOND = 1;
  public static final int HEART = 2;
  public static final int SPADE = 3;

  //Instant Variables
  private int r;
  private int s;
  private boolean face;
  /**
   * Construct a card of the given rank, suit and whether it is faceup or
   * facedown. The rank is an integer from 2 to 14. Numbered cards (2 to 10)
   * have a rank equal to their number. Jack, Queen, King and Ace have the ranks
   * 11, 12, 13, and 14 respectively. The suit is an integer from 0 to 3 for
   * Clubs, Diamonds, Hearts and Spades respectively.
   *
   * @param rank
   * @param suit
   * @param faceUp
   */
  public Card(int rank, int suit, boolean faceUp) {
    //FIX THIS
    r = rank;
    s = suit;
    face = faceUp;
  }

  /**
   * @return the faceUp
   */
  public boolean isFaceUp() {
    return face; //FIX THIS
  }

  /**
   * @param faceUp the faceUp to set
   */
  public void setFaceUp(boolean faceUp) {
    //FIX THIS
    face = faceUp;
  }

  /**
   * @return the rank
   */
  public int getRank() {
    return r; //FIX THIS
  }

  /**
   * @return the suit
   */
  public int getSuit() {
    return s;//FIX THIS
  }

  @Override
  public boolean equals(Object ob) {
    if (!(ob instanceof Card)) {
      return false;
    } else if (compareTo((Card) ob) == 0){
    Card c = (Card) ob;
    return true;
    } else {
    return false; //FIX THIS
    }
  }

  @Override
  public int hashCode() {//DO NOT MODIFY
    int hash = 7;
    hash = 31 * hash + this.getRank();
    hash = 31 * hash + this.getSuit();
    return hash;
  }

  @Override
  public int compareTo(Object obj) {//DO NOT MODIFY
    return compareTo((Card) obj);
  }

  //Compare rank. If the same, compare suits
  public int compareTo(Card c) {
    if (r < c.getRank()){
    return -1;
    } else if (r == c.getRank()){
        
    if (s < c.getSuit()){
    return -1;
    } else if (s == c.getSuit()){
    return 0;
    } else if (s > c.getSuit()){
    return 1;
    }
    
    } else if (r > c.getRank()){
    return 1;
    }
    
    return 0;//FIX THIS
  }

  /**
   * Return the rank as a String. For example, the 3 of Hearts produces the
   * String "3". The King of Diamonds produces the String "King".
   *
   * @return the rank String
   */
  public String getRankString() {
    if (r == 11){
    return "Jack";
    } else if (r == 12){
    return "Queen";
    } else if (r == 13){
    return "King";
    } else if (r == 14){
    return "Ace";
    } else {
    return String.valueOf(r);//FIX THIS
    }
  }

  /**
   * Return the suit as a String: "Clubs", "Diamonds", "Hearts" or "Spades".
   *
   * @return the suit String
   */
  public String getSuitString() {
    if (s == CLUB){
    return "Clubs";
    } else if (s == DIAMOND){
    return "Diamonds";
    } else if (s == HEART){
    return "Hearts";
    } else if (s == SPADE){
    return "Spades";
    }
    return ""; //FIX THIS
  }

  /**
   * Return "?" if the card is facedown; otherwise, the rank and suit of the
   * card.
   *
   * @return the String representation
   */
  @Override
  public String toString() {
    if (this.face == false){
    return "?";
    } else {
    return this.getRankString() + " of " + this.getSuitString();
    }//FIX THIS
  }

  public static void main(String[] args) {
    //Create 5 of clubs
    Card club5 = new Card(5, 0, true);
    System.out.println("club5: " + club5);
    Card spadeAce = new Card(14, SPADE, true);
    System.out.println("spadeAce: " + spadeAce);
    System.out.println("club5 compareTo spadeAce: "
            + club5.compareTo(spadeAce));
    System.out.println("club5 compareTo club5: "
            + club5.compareTo(club5));
    System.out.println("club5 equals spadeAce: "
            + club5.equals(spadeAce));
    System.out.println("club5 equals club5: "
            + club5.equals(club5));
  }
}
