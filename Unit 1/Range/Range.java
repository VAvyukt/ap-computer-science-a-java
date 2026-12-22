import java.io.*;
import java.util.*;
public class Range
{
  public static void main(String [] args) {
    Scanner kbReader = new Scanner(System.in);
    System.out.println("\nExperimenting....");
    int number = Integer.MAX_VALUE -2;
    String reply = " ";
    while (!reply.equals("x")){
      System.out.println("The current value is----> " + number);
      System.out.println("Enter....");
      System.out.println("h =  higher");
      System.out.println("l =  lower");
      System.out.println("x =  stop");
      reply = kbReader.next();
      if (reply.equals("h")) {
        number++;
      } else if (reply.equals("l")) {
        number--;
      } else if (reply.equals("x")) {
        System.out.println("Stopping...");
      } 
      else {
        System.out.println("That key doesn't do anything");
      }
    }
    System.out.println("Experiment Over");
  }
}