public class ShoeTester {
    public static void main(String[] args){
        Shoe s = new Shoe(2);
        
        System.out.println(s);
        
        s.shuffle(3);
        
        System.out.println(s.toString());
        
        System.out.println(s.drawCard());
    }
}