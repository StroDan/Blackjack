public class DealerTester {
    public static void main(String[] args){
        
        Player p = new Player();
        Shoe c = new Shoe(3);
        Dealer d = new Dealer(p, c);
        
        d.start();
        d.rules();
        
        d.readyShoe();
        
        p.playerBalance();
        
        d.giveCards();
        
        d.dealerHand();
        System.out.println(p.playerHand());
        
        d.playerOptions();
    }
}