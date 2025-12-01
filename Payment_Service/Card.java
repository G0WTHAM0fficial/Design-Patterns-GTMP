package Payment_Service;

 public abstract class Card implements PaymentMethod{
    //  private variables
    private int cardNo;
    private String cardName;
    //constructors
    public Card(int cardNo, String cardName) {
        this.cardNo = cardNo;
        this.cardName = cardName;
    }
    //getters
    public int getCardNo() {
        return cardNo;
    }
    public String getCardName() {
        return cardName;
    }


/* now implement via interface
    //we don't know what type of payment gateways is used for payment so that on this scenerio we use abstract class/interface
    abstract void pay(); //we just declare here and implement in respective payment gateway classes
 */
}
