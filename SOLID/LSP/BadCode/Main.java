package SOLID.LSP.BadCode;

public class Main {
    public static void main(String[] args) {
        ReadOnly r=new ReadOnly();
        r.readOnly();
        //r.write(); //throw exception - we make this to un access bz it throw error
        WriteFile w=new WriteFile();
        w.readOnly();
        w.write();
    }
}
