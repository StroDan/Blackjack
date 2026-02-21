import java.util.ArrayList;

public class Card {
    
    private String rank;
    private String suit;
    private int value;
    
    public Card(){
         rank = "";
         value = -1;
         suit = "";
    }
    
    public Card(String r, String s, int v){
        rank = r;
        value = v;
        suit = s;
    }
    
    public String getRank(){
        return rank;
    }
    
    public int getValue(){
        return value;
    }
    
    public String getSuit(){
        return suit;
    }
    
    public void setAce (boolean setEleven){
        if (getRank().equalsIgnoreCase("Ace")){
            if (setEleven == true){
                this.value = 11;              
            }
            else {
                this.value = 1;
            }
        }
    }
    
    public String toString(){
        return getRank() + " of " + getSuit() + " (value = " + getValue() + ")";
    }
}
