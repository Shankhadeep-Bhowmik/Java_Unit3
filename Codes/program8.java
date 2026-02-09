import java.io.*;
public class program8 {
  public static void main(String[] args) {
    try {
      FileInputStream fis = new FileInputStream("example.txt");
      System.out.println("File opened successfully");
    } catch (FileNotFoundException e) {
      // TODO: handle exception
      System.out.println("File not found!");
    }
  }
}
