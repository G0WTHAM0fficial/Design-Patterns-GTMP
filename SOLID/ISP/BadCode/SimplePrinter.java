package SOLID.ISP.BadCode;

public class SimplePrinter implements Machine{
    //due to simple printer it has only printer method but interface shares all methods when we implement
    @Override
    public void printer(Document doc) {
        System.out.println("Printing Document"+doc);
    }
//no need this method
    @Override
    public void scanner(Document doc) {
   throw new UnsupportedOperationException("This printer cannot have scanner");
    }
//no need this method
    @Override
    public void copier(Document doc) {
   throw new UnsupportedOperationException("This printer cannot have the copier");
    }

}
