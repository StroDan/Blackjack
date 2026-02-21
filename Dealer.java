import java.util.ArrayList;
import java.util.Scanner;

public class Dealer {
    //in future give a option to choose how many decks u want to play 1, 2 or 3
    private Shoe c;
    private Hand dh;
    private Player p;
    
    public Dealer(Player aPlayer, Shoe aShoe){
        
        this.p = aPlayer;
        this.c = aShoe;
        
        dh = new Hand();
    }
    
    public Dealer(Shoe c, Hand dh, Player p) {
        this.c = c;
        this.dh = dh;
        this.p = p;
    }
    
    public Hand giveDealerCards(){
        return dh;
    }
    
    public void dealerHand(){
        
        if(dh.getValue() <= 21){
            HiddenCard();
            System.out.println();
        }
        
        else if(dh.getValue() > 21){ 
            HiddenCard();
            System.out.println("You busted (Your value more than 21)" + "\n");
        }
    }
    
    public void readyShoe(){
        c.shuffle(3);
    }
    
    public void rules(){
        System.out.println("==================================================");
        System.out.println("General Rules:");
        System.out.println("In Blackjack, the goal is to get as close to 21 as possible without exceeding");
        System.out.println("it, aiming to beat the dealer's hand. Number cards count as their face value,");
        System.out.println("face cards (J, Q, K) count as 10, and an Ace can be 1 or 11.");
        System.out.println("Special Situations:");
        System.out.println("Blackjack: A hand consisting of an Ace and a 10-value card (10, J, Q, K)");
        System.out.println("on the first two cards is called a 'blackjack' and is a strong hand.");
        System.out.println("Bust: Exceeding 21 results in an automatic loss.");
        System.out.println("Doubling Down: Players can double their bet and receive one more card after their first two cards.");
        System.out.println("==================================================");
    }
    
    public void giveCards(){
        System.out.println("Adding cards to hands...");
        p.givePlayerCards().addCard(c.drawCard());
        dh.addCard(c.drawCard());
        p.givePlayerCards().addCard(c.drawCard());
        dh.addCard(c.drawCard());
        System.out.println();
    }
    
    public void HiddenCard(){
        System.out.println("Dealer face up card: " + dh.getHand().get(0).toString());
        System.out.println("Dealer second card HIDDEN");
        System.out.println("Dealer hand value: UNKNOWN");
        //"[Hidden Card]"
    
    }
    
    public void start(){
        Scanner reader = new Scanner(System.in);
        System.out.println("Player name: ");
        String name = reader.nextLine();
        
        System.out.println("Hello player " + name + " today we would play Black Jack.");
        System.out.println("How many decks does player want to play: ");
        
        int decks = reader.nextInt();
    }
    
    // player can hit, dobledown, pass etc. (by choose 1, 2, 3 ...)
    public void playerOptions(){
        Scanner reader = new Scanner(System.in);
        System.out.println("==================================================");
        System.out.println("Would you like to (1)Hit, (2)Stand or (3)Doubledown?");
        int choice = reader.nextInt();
        boolean dd = false;
        while(p.givePlayerCards().getValue() <= 21 && dd == false){
            if(choice == 1){
                p.givePlayerCards().addCard(c.drawCard());
                System.out.println("You draw a: " + p.playerHand());
            }
                
            else if(choice == 2){
                System.out.print(p.playerHand());
                dealerHit();
                System.out.println(giveDealerCards());
                break;
            }
                
            else if(choice == 3){
                System.out.println("You can add only one card");
                System.out.println("Your bet has doubled: " + p.playerBet()*2);
                System.out.println();
                p.setBet(p.playerBet());
                p.givePlayerCards().addCard(c.drawCard());
                System.out.print(p.playerHand());
                dealerHit();
                System.out.println(giveDealerCards());
                dd = true;
            }
            
            if (dd == false && p.givePlayerCards().getValue() <= 21){
                System.out.println("==================================================");
                System.out.println("Would you like to (1)Hit or (2)Stand");
                choice = reader.nextInt();
               
                while(choice != 2 && p.givePlayerCards().getValue() <= 21){
                    if(choice == 1){
                        p.givePlayerCards().addCard(c.drawCard());
                        System.out.println("You draw a: " + p.playerHand());
                    }
                    
                    else if(choice == 2){
                        System.out.print(p.playerHand());
                        dealerHit();
                        System.out.println(giveDealerCards());
                    }
                    
                    if (p.givePlayerCards().getValue() > 21){
                        choice = 2;
                    }
                    else{
                        System.out.println("==================================================");
                        System.out.println("Would you like to (1)Hit or (2)Stand");
                        choice = reader.nextInt();
                    }
                    
                } 
            }
        }
    }
    
    public void checkResult(){
        if(p.givePlayerCards().itsBJ()){
            System.out.println("==================================================");
            System.out.println("Player WIN BLACKJACK");
            p.addPlayerMoney(p.playerBet() * 2);
            System.out.println("=================================================");
        }
        else if(p.givePlayerCards().survive5Cards()){
            System.out.println("==================================================");
            System.out.println("Player WIN SURVIVE 5 CARDS");
            p.addPlayerMoney(p.playerBet() * 2);
            System.out.println("=================================================");
        }
        else if(p.givePlayerCards().getValue() == 21){
            System.out.println("==================================================");
            System.out.println("Player WIN");
            p.addPlayerMoney(p.playerBet());
            System.out.println("=================================================");
        }
        else if(p.givePlayerCards().getValue() == giveDealerCards().getValue()){
            System.out.println("==================================================");
            System.out.println("TIE");
            System.out.println("=================================================");
        }
        else {
            if(dh.getValue() < p.givePlayerCards().getValue() && p.givePlayerCards().getValue() <= 21){
                System.out.println("==================================================");
                System.out.println("Player WIN");
                p.addPlayerMoney(p.playerBet());
                System.out.println("=================================================");
            }
            else if(p.givePlayerCards().getValue() > 21){
                System.out.println("==================================================");
                System.out.println("Player LOSE (player busted)");
                p.addPlayerMoney(p.playerBet() * -1);
                System.out.println("=================================================");
                if(p.playerMoney() <= 0){
                    System.out.println("PLEASE LEAVE THE TABLE!!! (Your balance is 0)");
                    System.out.println("(•_•)");
                    System.out.println("  (ง )ง");
                    System.out.println("/︶|");
                }
            }
            else if(dh.getValue() > p.givePlayerCards().getValue() && dh.getValue() <= 21){
                System.out.println("==================================================");
                System.out.println("Player LOSE");
                p.addPlayerMoney(p.playerBet() * -1);
                System.out.println("=================================================");
                if(p.playerMoney() <= 0){
                    System.out.println("PLEASE LEAVE THE TABLE!!! (Your balance is 0)");
                    System.out.println("(•_•)");
                    System.out.println("  (ง )ง");
                    System.out.println("/︶|");
                }
            }
            else if(dh.getValue() > 21){
                System.out.println("==================================================");
                System.out.println("Player WIN (dealer busted)");
                p.addPlayerMoney(p.playerBet());
                System.out.println("=================================================");
            }
        }
    }
    
    public void dealerHit(){
        System.out.println("=================================================");
        while(dh.getValue() < 16){
            System.out.println("Dealer Hit");
            dh.addCard(c.drawCard());
        }
        if (dh.getValue() >= 16){
            System.out.println("Dealer Stand");
        }
    }
    
    public String toString(){
        String str = "Cards on Dealer's hand: ";
        
        return str;
    }
}