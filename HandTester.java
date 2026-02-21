public class HandTester {
    public static void main(String[] args){
        Hand h = new Hand();
        
        Card c1 = new Card ("Ace", "Spades", 11);
        Card c2 = new Card ("King", "Spades", 10);
        Card c3 = new Card ("Ace", "Diamond", 11);
        Card c4 = new Card ("4", "Diamond", 4);
        Card c5 = new Card ("2", "Spades", 2);
        Card c6 = new Card ("3", "Hearts", 3);
        Card c7 = new Card("Queen", "Clubs", 10);
        
        h.addCard(c1);
        h.addCard(c2);
        
        System.out.println("First two Cards added into hand..");
        System.out.println(h);
        
        System.out.println("You got Black Jack: " + h.itsBJ());
        System.out.println("=================================");        
        System.out.println("Three more Cards added into hand..");
        h.addCard(c3);
        h.addCard(c5);
        h.addCard(c6);
        
        System.out.println("You survived 5 cards: " + h.survive5Cards());
        
        System.out.println(h.toString());
        
        System.out.println("Clearing hand..");
        System.out.println("================================="); 
        h = new Hand();
        
        System.out.println("Adding three cards..");
        h.addCard(c2);
        h.addCard(c7);
        h.addCard(c4);
        System.out.println(h);
        
        
    }
}