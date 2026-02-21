public class DeckTester {
    public static void main(String[] args){
        Deck d = new Deck();
        
        System.out.println(d.toString());
        d.shuffle(2);
        System.out.println(d.toString());
        
        System.out.println(d.drawCard());
    }
}