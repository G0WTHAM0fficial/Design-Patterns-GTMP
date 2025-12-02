package SOLID.ISP.BadCode;

public class Main {
    public static void main(String[] args) {
        Document d = new Document();
        MultiPurposeMachine mpm = new MultiPurposeMachine();
        mpm.copier(new Document());


    }
}
