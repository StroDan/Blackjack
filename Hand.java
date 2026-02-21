import java.util.ArrayList;

public class Hand {
    
    private ArrayList<Card> hand;
    
    
    public Hand(){
         hand = new ArrayList<Card>();
    }
    
    public Hand(ArrayList<Card> hand) {
        this.hand = hand;
      }
    
    public ArrayList<Card> getHand() {
        return hand;
    }
    
    public boolean itsBJ(){
        if (hand.size() == 2){
           if(getValue() == 21){
               return true;
           }
        }
        
        return false;
    }
    
    public boolean survive5Cards(){
        if (hand.size() == 5 && getValue() <= 21){
            return true;
        }
        
        return false;
    }
    
    public void clearHands(){
        hand.clear();
    }
    
    //add method which would show value on hand and if u want can add by one card and show changed value,
    //if under or equal 21 play, else stop game you "Lose"
    public void addCard(Card c){
        if(hand.size() < 6){
                if(c.getRank().equalsIgnoreCase("Ace") && getValue() > 21){
                        c.setAce(false);
                }
                else if(c.getRank().equalsIgnoreCase("Ace") && getValue() <= 21){
                    c.setAce(true);
                }
        }
        else {
            System.out.println("Your Hand can have only 5 cards");
        }
        
        hand.add(c);
        
        // Check if we can change any Ace to 1
        int x = 0;
        while (x < hand.size() && getValue() > 21){
            if(hand.get(x).getRank().equalsIgnoreCase("Ace")){
                hand.get(x).setAce(false);
            }
            x++;
        }
    }
    
    public int getValue(){
        int result = 0;
        
        for(int i = 0; i < hand.size(); i++){
            result += hand.get(i).getValue();
        }
        
        return result;
    }
    //need to finish
    public String toString(){
        String str = "";
        
        for(Card h: hand){
            str += "\n" + h.toString();
        }
        
        if(getValue() <= 21){
            return str + "\nTotal value is: " + getValue();
        }
        
        else if(getValue() > 21){ 
            return str + "\nTotal value is: " + getValue();
        }
        return null;
    }
}