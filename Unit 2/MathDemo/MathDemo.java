public class MathDemo
{
  public static void main(String [] args) {
    System.out.println("\nObserving Math Demo....");
    int x = -47;
    System.out.println("#1 absolute value of " + x + " is: " + Math.abs(x));
    
    int y = 23;
    System.out.println("#2 larger of " + x + " and " + y + " is: " + Math.max(x,y));
    
    x = 2;
    y = 4;
    System.out.println("#3 " + x + " to the power of " + y + " is: " + Math.pow(x,y));
    
    System.out.println("#4 a random number is: " + Math.random());
    
    System.out.println("#5 98.6528 rounded is: " + Math.round(98.6528));

    double z = 3 + Math.min(7,2) * 4;
    System.out.println("#6  3 + Math.min(7,2) * 4 = " + z);
  }
}