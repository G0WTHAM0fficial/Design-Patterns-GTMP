package SOLID.LSP.BadCode;

public class ReadOnly extends File {
    @Override
    public void write() { //we create an object and call this method which is show so it might cause error if we don't handle exception
        throw new UnsupportedOperationException("we cannot write from read only object");
    }
}

