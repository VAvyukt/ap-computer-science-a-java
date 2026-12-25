public class StringDemo
{
  public static void main(String [] args){
    System.out.println("\nConcatenation and Escapes....");
    
    String y = new String("chocolate");
    System.out.println("#0 y= " + y);
    
    String x = "a" + "b";
    System.out.println("#1 x= " + x);
    
    x += "c";
    System.out.println("#2 x= " + x);
    
    x = "K" + 9;
    System.out.println("#3 x= " + x);
    
    System.out.println("#4 n o p");
    
    System.out.println("#5 \n o p");
    
    System.out.println("#6 \"");
    
    System.out.println("#7 \\");
  }
}