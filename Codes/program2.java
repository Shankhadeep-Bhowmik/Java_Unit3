public class program2 extends Exception{
  program2(String msg){
    super(msg);
  }
  static void validateAge(int age) throws program2{
    if(age < 18){
      throw new program2("Invalid age");
    }else{
      System.out.println("Valid age");
    }
  }
  public static void main(String[] args) {
    try{
      validateAge(16);
    }catch(program2 e){
      System.out.println(e.getMessage());
    }
  }
}
