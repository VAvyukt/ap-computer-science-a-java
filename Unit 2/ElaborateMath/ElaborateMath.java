public class ElaborateMath
{
  public static void main(String [] args){
    System.out.println("\nUsing Wrapper and Math Classes....");
    // #1 Create an instance of the Integer class called i1
    Integer i1 = new Integer(108); //The number that is assigned to the i1 instance does not matter.
    // #2 Use i1 to display the MIN_VALUE of this class.
    System.out.println("Min value of Integer class: " + i1.MIN_VALUE);
    // #3 Use i1 and the toString() method to display the value of i1.
    System.out.println("i1: " + i1.toString());
    // #4 Create an instance of the Double class named d1.
    Double d1 = new Double(108.0);
    // #5 Use d1 to display the MAX_VALUE of this class.
    System.out.println("Max value of Double class: " + d1.MAX_VALUE);
    // #6 Use d1 and the compareTo( ) method to compare d1 to the value 98.6
    System.out.println("Comparing 108.0 to 98.6: " + d1.compareTo(98.6));
    // #7 Use the math method "min( )" to display the smaller of 101 and 52.
    System.out.println("Smaller of 101 & 52: " + Math.min(101, 52));
    // #8 Use the math method "pow( )" in an expression that adds 7 to 3 to the 3rd power.
    double expression = 7 + Math.pow(3,3);
    System.out.println("Expression 7 + 3^3 = " + expression);
  }
}