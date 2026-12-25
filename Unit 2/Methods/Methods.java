public class Methods
{
  public static void main(String [] args) {
    System.out.println("\nObserving String Methods.......");
    String phrase = new String("Texas");
    System.out.println("#1 the String value is: " + phrase);

 

  System.out.println("#2 the String length is: " + phrase.length());
    


    System.out.println("#3 the 3rd - 4th characters are: " + phrase.substring(2,4));
    


    System.out.println("#4 the 2nd - last characters are: " + phrase.substring(1));
    


    System.out.println("#5 the index number of x is: " + phrase.indexOf("x"));
    

 


    System.out.println("#6 the String equals Ohio: " + phrase.equals("Ohio"));
 

 

  
    System.out.println("#7 the String equals Texas: " + phrase.equals("Texas"));
    


    System.out.println("#8 the compareTo( ) method returns: " + phrase.compareTo("Ohio"));
    


    System.out.println("#9 the compareTo( ) method returns: " + phrase.compareTo("Wyoming"));
    

 


    System.out.println("#10 you can get a single character: " + phrase.substring(2,3));
  }
}