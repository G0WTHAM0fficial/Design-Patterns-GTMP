package SOLID.ISP.GoodCode;


public class Main {
    public static void main(String[] args) {
        MultiPurposeMachine mpm1=new MultiPurposeMachine();
        mpm1.print();
        mpm1.copy();
        mpm1.scan();
        SimplePrinter sp=new SimplePrinter();
        sp.print();
    }
}
