import java.util.ArrayList;

public class Deck {
    
    private ArrayList<Card> decks;
    
    public Deck(){
        decks = new ArrayList<Card>();
        
        //suit
        for (int i = 1; i <= 4; i++){
            String r = "";
            String s = "";
            int v = -1;
            
            if (i == 1){
                s = "Hearts";
            }
            else if (i == 2){
                s = "Clubs";
            }
            else if (i == 3){
                s = "Spades";
            }
            else if (i == 4){
                s = "Diamonds";
            }
            //rank and value
            for (int j = 1; j <= 13; j++){
                if (j == 1){
                    r = "Ace";
                    v = 11;
                }
                else if (j == 2){
                    r = "King";
                    v = 10;
                }
                else if (j == 3){
                    r = "Queen";
                    v = 10;
                }
                else if (j == 4){
                    r = "Jack";
                    v = 10;
                }
                else if (j == 5){
                    r = "10";
                    v = 10;
                }
                else if (j == 6){
                    r = "9";
                    v = 9;
                }
                else if (j == 7){
                    r = "8";
                    v = 8;
                }
                else if (j == 8){
                    r = "7";
                    v = 7;
                }
                else if (j == 9){
                    r = "6";
                    v = 6;
                }
                else if (j == 10){
                    r = "5";
                    v = 5;
                }
                else if (j == 11){
                    r = "4";
                    v = 4;
                }
                else if (j == 12){
                    r = "3";
                    v = 3;
                }
                else if (j == 13){
                    r = "2";
                    v = 2;
                }
                
                Card temp = new Card(r, s, v);
                decks.add(temp);
            }
        }

    }
    
    public Deck(ArrayList<Card> decks) {
        this.decks = decks;
    }
    
    public ArrayList<Card> getDecks() {
        return decks;
    }
    
    public void shuffle(int n){
        ArrayList<Card> shuffled = new ArrayList<Card>();
        
        for(int i = 0; i < n; i++){
            while (decks.size() > 0){
              int location = (int)(Math.random()*decks.size());
              Card removed = decks.remove(location);
              shuffled.add(removed);
            }
        }

        decks = shuffled;
    }
    
    public Card drawCard(){
        if (decks.size() > 0){
            return decks.remove(0);
        }
        
        else{
            return null;
        }
    }
    
    public String toString() {
        String str = "";
        
        for (Card c: decks){
            str += c.toString() + "\n";
        }
        
        return str;
    }
}