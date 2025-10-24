public class Player {
    private  String players;
    private Hand hand;

    public Player(String player1){
    this.players = player1;
    this.hand = new Hand();

}
public String getPlayer1(){
        return players;
}
        public Hand getHand(){
        return hand;
}
    public int getScore(){
        return hand.getValue();
    }

    @Override
    public String toString() {
        return players + "Player's hand: " + hand.getValue();
    }
}
