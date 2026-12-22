public class Elab
{
  public static void main(String [] args) {
    //#1 Create a double named "temp" and give it the value 98.6
    double temp = 98.6;
    
    //#2 Create an int named "digital", cast "temp" to an int 
    // and put the value in "digital" & print its value to verify
    int digital = (int)(temp);
    System.out.println("digital: " + digital);
    
    //#3 Create a double named "ice" and put the number 31.1 in it.
    double ice = 31.1;
    
    //#4 Create an int named "freeze" and cast "ice" to put it in 
    // "freeze", but also, make an addition so it rounds the value 
    // up to 32. Print its value to verify
    int freeze = (int)(ice + 1);
    System.out.println("freeze: " + freeze);
    
    //#5 Create a double named "negative" and put the value -99.1 in it.
    double negative = -99.1;
    
    //#6 Create an int named "minus", make a subtraction from "negative" 
    // so that it rounds to -100. Print it to verify.
    int minus = (int)(negative - 0.5);
    System.out.println("minus: " + minus);
  }
}