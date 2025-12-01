package Payment_Service;

public class CreditCard extends Card{
    //constructor
    public CreditCard(int cardNo, String cardName) {
        //calling parent Card constructor from here
        super(cardNo, cardName);
    }

    @Override
    public void pay() {
        System.out.println("Making payments via CreditCard");
    }
}
