package SOLID.LSP.GoodCode;

public class WriteFile extends ReadFile implements Writeable{
  //access read() from parent class
   public void write(){
       System.out.println("Writing to the file");
   }
}
