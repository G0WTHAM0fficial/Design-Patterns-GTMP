package SOLID.ISP.BadCode;

public class MultiPurposeMachine implements Machine{
    //due to multipurpose machine it have every method in interface
    @Override
    public void printer(Document doc) {
        System.out.println("Printing document");
    }

    @Override
    public void scanner(Document doc) {
        System.out.println("Scanning document");

    }

    @Override
    public void copier(Document doc) {
        System.out.println("Coping document");

    }
}
