public class CardTester {
    public static void main(String[] args){
        Card c1 = new Card ("Ace", "Spades", 11);
        Card c2 = new Card();
        
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("_____________________________");
        System.out.println("Rank of c1 = " + c1.getRank());
        System.out.println("Suit of c1 = " + c1.getSuit());
        System.out.println("Value of c1 = " + c1.getValue());
        
        c1.setAce(false);
        System.out.println();
        System.out.println("Rank of c1 = " + c1.getRank());
        System.out.println("Suit of c1 = " + c1.getSuit());
        System.out.println("Value of c1 = " + c1.getValue());
    }
}