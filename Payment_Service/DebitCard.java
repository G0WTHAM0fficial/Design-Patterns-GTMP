package Payment_Service;

public class DebitCard extends Card {
    //constructor
    public DebitCard(int cardNo, String cardName){
        //calling parent class properties for debitcard
        super(cardNo,cardName);
    }

    @Override
    public void pay() {
        System.out.println("Making payments via DebitCard");
    }
}
