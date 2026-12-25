public class StringStuff
{
  public static void main(String [] args){
    System.out.println("\nObserving Strings and Their Methods....");
    String s1 = "hello";
    System.out.println("#1 s1 = " + s1);
    
    String s2 = new String("jello");
    System.out.println("#2 s2 = " + s2);
    
    String s3 = "abcdefghijklmnopqrstuvwxyz";
    System.out.println("#3 s3 capitalized = " + s3.toUpperCase());
    
    System.out.println("#4 s3 = " + s3);
    System.out.println("#5 s3 substring = " + s3.substring(15,22));
    System.out.println("#6 String literal = " + "MELLO".toLowerCase());
  }
}