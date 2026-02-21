public class Game {
    public static void main(String[] args){
        
        Player p = new Player();
        Shoe c = new Shoe(3);
        Dealer d = new Dealer(p, c);
        
        d.rules();
        d.start();
        while(p.playerMoney() > 0){
            d.readyShoe();
            
            p.playerBalance();
            
            d.giveCards();
            
            d.dealerHand();
            System.out.println(p.playerHand());
            
            d.playerOptions();
            d.checkResult();
            d.giveDealerCards().clearHands();
            p.givePlayerCards().clearHands();
        }
    }
}