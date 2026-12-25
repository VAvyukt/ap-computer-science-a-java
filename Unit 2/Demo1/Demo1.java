public class Demo1
{
  public static void main(String [] args){
    Demo1 d1 = new Demo1(); 
    Demo1 d2 = null;


    d1.showTitle();


    System.out.println("#1 " + d1.add(5,3));


    int x = 5*d1.add(1,2);
    System.out.println("#2 " + x);


    //int y = 3*d2.add(2,3);
    //Attempts to use a method from the d2 instance, but throws a 
    //nullPointerException at runtime as d2 is declared as null in line 5.
  }
  public int add(int num1, int num2) {
    return num1 + num2;
  }
  
  public void showTitle() {
    System.out.println("\nObserving void and non-void methods....");
  }
  public Demo1(){
      // the constructor does not set any values.
  }
}