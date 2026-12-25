public class ElaborateStrings
{
  public static void main(String [] args) {
    System.out.println("\nUsing Strings....");
    // #1- Create a String named "first" 
    // and use a string literal to put your first name in it.
    String first = "Vivaan";
    
    // #2- Create a String named "last"
    // by using a String constructor.
    String last = new String("Agrawal");
    
    // #3- Create a String named "name"
    // by concatenating the Strings first and last.
    // Print the value of name.
    String name = first + " " + last;
    System.out.println("name: " + name);
    
    // #4- Use the length( ) method to get and print 
    // the number of characters in the String called first.
    System.out.println("number of characters: " + first.length());
    
    // #5- Use the substring( ) method to print only 
    // the first letter of the String called last.
    System.out.println("first letter: " + last.substring(0, 1));
    
    // #6- Use the substring( ) method to print only
    // 3 letters from your first name.
    System.out.println("3 letters: " + first.substring(0, 3));
    
    // #7- Use the indexOf( ) method to print the 
    // index number of a vowel in your first name.
    System.out.println("Vowel index: " + first.indexOf("a"));
  }
}