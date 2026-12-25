public class Timer
{
  int seconds;
  String sound;
  
  public static void main(String [] args) {
    System.out.println("\nCreating Objects...");
    // Example #1: Create an instance of Timer called t1, 
    // using the constructor with no arguments.
    Timer t1 = new Timer();
    
    // Example #2: Call the "runtimer method for t1 
    // inside of a print statement.
    System.out.println("t1= " + t1.runTimer());
    
    // Instruction #1: Create an instance of Timer called t2,
    // using the constructor with no arguments.
    Timer t2 = new Timer();
    
    // Instruction #2: Call the "runtimer method for t2 
    // inside of a print statement.
    System.out.println("t2= " + t2.runTimer());
    
    // Instruction #3: Create an instance of Timer called t3,
    // using the constructor with arguments "Ding!" and 7
    Timer t3 = new Timer("Ding!", 7);

    // Instruction #4: Call the "runtimer method for t3 
    // inside of a print statement.
    System.out.println("t3= " + t3.runTimer());
    
    // Instruction #5: Create an instance of Timer called t4,
    // using the constructor with arguments, use your own values
    Timer t4 = new Timer("Beep Beep!", 15);

    // Instruction #6: Call the "runtimer method for t4 
    // inside of a print statement.
    System.out.println("t4= " + t4.runTimer());
  }
  public Timer(){
    sound = "buzzzzz";
    seconds = 10;
  }
  public Timer(String noise, int time){
    sound = noise;
    seconds = time;
  }
  public void setTime(int time){
    seconds = time;   
  }
  public String runTimer(){
    String response ="Countdown...";
    while (seconds > 0){
      response = response + seconds + " ";
      seconds--;
    }
    response = response + sound;
    return response;
  }
}