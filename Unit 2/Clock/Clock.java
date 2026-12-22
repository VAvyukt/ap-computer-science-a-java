public class Clock
{
  private int hour;
  private int minute;
  
  public static void main(String [] args) {
    System.out.println("Observing the Clock class......");
    Clock c1 = new Clock();
    Clock c2 = new Clock(9, 59);
    System.out.println("c1 = " + c1.showClock());
    System.out.println("c2 = " + c2.showClock());
    c1.advanceHour();
    c1.advanceMinute();
    System.out.println("c1 = " + c1.showClock());
    c2.advanceMinute();
    System.out.println("c2 = " + c2.showClock());
  }
    
  public Clock(){
    hour = 1;
    minute = 0;
  }

  public Clock(int hr, int min) {
    hour = hr;
    minute = min;
  }
  
  String showClock(){
    String result = " " + hour + ":" + minute;  
    return result;
  }
  public void advanceHour() {
    hour++;
    if (hour> 12) {
      hour = 1;
    }
  }
  public void advanceMinute() {
    minute++;
    if (minute > 59) {
      hour++;
      minute = 0    ;
    }
  }
}