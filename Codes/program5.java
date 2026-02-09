public class program5 {
  public static void main(String[] args) {
    try {
      System.out.println("Outer try block");
      try {
        int[] arr = new int[3];
        System.out.println(arr[5]);
      } catch (Exception e) {
        System.out.println("Inner catch: invalid"+e.getMessage());
      }
      int x = Integer.parseInt("abc");
    } catch (Exception e) {
      System.out.println("Outer catch : "+e.getMessage());
    }
  }
}
