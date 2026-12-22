public class Casting
{
   public static void main(String [] args) {
      int a = 1;
      double b = (double)(a);
      int c = (int)(b);
      System.out.println("\nObserve Casting......");
      System.out.println("a is: " + a);
      System.out.println("b is: " + b);
      System.out.println("c is: " + c);
      System.out.println("\nObserve Rounding......");
      double d = 2.35;
      int e = (int)(d + 0.5);
      System.out.println("d is: " + d);
      System.out.println("e is: " + e);
      System.out.println("\nObserve Number Range......");
      int f = Integer.MIN_VALUE;
      int g = f - 3;
      int h = Integer.MAX_VALUE;
      int i = h + 3;
      System.out.println("f is: " + f);
      System.out.println("g is: " + g);
      System.out.println("h is: " + h);
      System.out.println("i is: " + i);
      
      byte j = Byte.MAX_VALUE;
      short k = Short.MAX_VALUE;
      long l = Long.MAX_VALUE;
      double m = Double.MAX_VALUE;
      float n = Float.MAX_VALUE;
      
      System.out.println("\n" + j);
      System.out.println(k);
      System.out.println(l);
      System.out.println(m);
      System.out.println(n);
   }
}