public class Both
{
  public static void main(String [] args) {
    System.out.println("\nObserving void and non-void methods....");
    Both b1 = new Both();
    double myDemo1 = b1.demo(3);
    System.out.println("Example #A: " + myDemo1);
    double myDemo2 = 3+b1.demo(4);
    System.out.println("Example #B: " + myDemo2);
    // Instruction #1- Use the b1 instance to call the printMsg method.
    // read the definition to see if it needs a parameter
    System.out.print("Instruction #1: ");
    b1.printMsg("Hello from the printMsg method!");
    
    // Instruction #2- Use the b1 instance to call the multiply method.
    // have the results go into a variable named "result1", 
    // then print the value of result
    int result1 = b1.multiply(10, 5);
    System.out.println("Instruction #2: " + result1);
    
    // Instruction #3- Use the b1 instance to call the multiply method.
    // Imbed the call in a simple math expression. Have the expression
    // set the value of a variable named "result2"
    // then print the value of result2.
    int result2 = (b1.multiply(5, 2) + 10);
    System.out.println("Instruction #3: " + result2);
  }
  
  public int multiply(int a, int b) {
      return a*b;
  }
  
  public void printMsg(String msg){
    System.out.println(msg);
  }
  
  public double demo(int a){
    return a*2.0;
  }
  
  public Both() {
    // Default constructor
  }
}