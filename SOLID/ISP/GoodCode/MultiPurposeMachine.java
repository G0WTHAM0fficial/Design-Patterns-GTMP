package SOLID.ISP.GoodCode;

public class MultiPurposeMachine implements Printer,Scanner,Copier{
    @Override
    public void copy() {
        System.out.println("Coping document");
    }

    @Override
    public void print() {
        System.out.println("Printing document");
    }

    @Override
    public void scan() {
        System.out.println("Scanning document");
    }
}
