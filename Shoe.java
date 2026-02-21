import java.util.ArrayList;

public class Shoe {
    //in future give a option to choose how many decks u want to play 1, 2 or 3
    private ArrayList<Card> chooseDeck;
    
        public Shoe(int n){
        chooseDeck = new ArrayList<Card>();
        Deck d = new Deck();
        
        for(int j = 0; j < n; j++){
            for(int i = d.getDecks().size() - 1; i >= 0 ; i--){
                Card c = d.getDecks().remove(i);
                chooseDeck.add(c);
            }
        }
        
    }
    
    public Shoe(ArrayList<Card> chooseDeck) {
        this.chooseDeck = chooseDeck;
      }
    
    public ArrayList<Card> getChooseDeck() {
        return chooseDeck;
    }
    
    public void shuffle(int n){
        ArrayList<Card> shuffled = new ArrayList<Card>();
        
        for(int i = 0; i < n; i++){
            while (chooseDeck.size() > 0){
              int location = (int)(Math.random()*chooseDeck.size());
              Card removed = chooseDeck.remove(location);
              shuffled.add(removed);
            }
        }

        chooseDeck = shuffled;
    }
    
    public Card drawCard(){
        if (chooseDeck.size() > 0){
            return chooseDeck.remove(0);
        }
        
        else{
            return null;
        }
    }
    
    public String toString(){
        String str = "";
        
        for (Card cD: chooseDeck){
            str += cD.toString() + "\n";
        }
        
        return str;
    }
}