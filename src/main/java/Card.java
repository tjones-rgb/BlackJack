public class Card {
    private String suit;
    private String value;
    private  boolean faceUp;


    public Card(String suit, String value){
        this.suit = suit;
        this.value = value;
        this.faceUp = false;
    }
    public String getSuit(){
        return suit;
    }
   public String getValue(){
        return value;
    }
public void flip(){
        faceUp = !faceUp;
}
public int getPointvalue(){
        switch (value){
            case "J":
            case "Q":
            case "K":
                return 10;
            case "A":
                return 11;
            default:
                return Integer.parseInt(value);
        }
}

    @Override
    public String toString() {
        return value + " of " + suit;
    }
}
