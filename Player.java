import java.util.ArrayList;
import java.util.Scanner;

public class Player {
    private Hand ph;
    private int money;
    private int bet;
    
    public Player(){
        ph = new Hand();
        money = 100;
        bet = 0;
    }
    
    public Player(Hand ph, int money) {
        this.ph = ph;
        this.money = money;
        bet = 0;
    }
    
    public Hand givePlayerCards(){
        return ph;
    }

    
    public String playerHand(){
        String str = "Cards on Player's hand: " + givePlayerCards();
        
        if(ph.getValue() <= 21){
            return str + "\n";
        }
        
        else if(ph.getValue() > 21){ 
            return str + "\nYou busted (Your value more than 21)" + "\n";
            //playerMoney() -= playerBet();
        }
        
        return null;
    }
    
    public int playerBalance(){
        Scanner reader = new Scanner(System.in);
        //money = 100;
        if(playerMoney() > 0){
            System.out.println("IF YOU WANT TO LEAVE THE TABLE CLICK(0)");
            System.out.println("You have $" + playerMoney() + ", how much would you like to bet?");
            int pbet = reader.nextInt();
            bet = pbet;
            if(pbet == 0){
                System.out.println("Thank you for playing. Have a wonderfull day)");
                System.exit(0);
            }
            else if(pbet > playerMoney()){
                System.out.println("You cannot bet more than your balance. Please enter AVAILABLE amount of money!!!");
                System.out.println("You have $" + playerMoney() + ", how much would you like to bet?");
                pbet = reader.nextInt();
                bet = pbet;
                if(pbet > playerMoney()){
                    System.out.println("You cannot bet more than your balance. PLEASE LEAVE THE TABLE!!!");
                    System.out.println("(•_•)");
                    System.out.println("  (ง )ง");
                    System.out.println("/︶|");
                    System.exit(0);
                }
            }
        }
        else{
            System.out.println("PLEASE LEAVE THE TABLE!!! (Your balance is 0)");
            System.out.println("(•_•)");
            System.out.println("  (ง )ง");
            System.out.println("/︶|");
        }
        
        return -1;
    }
    
    public int playerMoney(){
        return money;
    }
    
    public void addPlayerMoney(int amount){
        money += amount;
    }
    
    public int playerBet(){
        return bet;
    }
    
    public void setBet(int amount){
        bet += amount;
    }
    
    public String toString(){
        String str = "Cards on Player's hand: ";
        
        return str;
    }
}