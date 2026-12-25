public class Wrapper {
  public static void main(String [] args) {
    System.out.println("\nObserving Wrapper Classes....");
    
    Integer i1 = new Integer(3);
    System.out.println("#1 i1 = " + i1);
    
    System.out.println("#2 the largest value an Integer can hold is: " + Integer.MAX_VALUE);
    
    System.out.println("#3 the smallest value an Integer can hold is: " + i1.MIN_VALUE);
    
    System.out.println("#4 the value of i1 is: " + i1.intValue( ));
  }
}