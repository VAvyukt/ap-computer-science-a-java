public class OverLoad
{
  public static void main(String [] args) {
    System.out.println("\nObserving Overloaded Methods....");
    OverLoad ol1 = new OverLoad();
    int x = ol1.add(7,4);
    System.out.println("#1 = " + x);


    double y = ol1.add(98.6,32.7);
    System.out.println("#2 = " + y);
  }
  public int add(int num1,int num2){
    System.out.println("int add");
    return num1 + num2;
  } 
  public double add(double num1, double num2) {
    System.out.println("double add");
    return num1 + num2;
  }
  public OverLoad(){
    // no variables set
  }
}