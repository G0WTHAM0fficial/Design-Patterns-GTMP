package SOLID.LSP.GoodCode;

public class Main {
    public static void main(String[] args) {

        ReadFile r=new ReadFile();
        r.read();
        //r.write(); //unable to access this method
        WriteFile w=new WriteFile();
        w.write();
        w.read();

    }
}
