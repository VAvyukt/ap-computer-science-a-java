public class FireWorks
{
  int fuse;
  String noise;
  int size;
  
  public static void main(String [] args) {
    System.out.println("\nObserving FireWorks....");
    FireWorks f1 = new FireWorks(6,"bam", 10);
    f1.light();
    System.out.println("f1's old sound was: " + f1.changeNoise("kaboom!"));
    f1.changeFuse(13);
    f1.light();
  }
  
  public FireWorks(int timer, String sound, int explosion){
    fuse = timer;
    noise = sound;
    size = explosion;
  }
  
  public String changeNoise(String newNoise) {
    String temp = noise;
    noise = newNoise;
    return temp;
  }
  
  public void changeFuse(int newFuse){
    fuse = newFuse;
  }

  public void light( ){
    String explosion = "";
    for (int i = fuse; i> 0; i--) {
      explosion = explosion + " " + i;
    }
    explosion = explosion + "-->";
    explosion = explosion + " " + noise.toUpperCase().substring(0, noise.length()/2);
    for (int i = 0; i< size; i++){
      explosion = explosion  + noise.toUpperCase().substring(noise.length()/2,noise.length()/2+1);
    }
    explosion = explosion + noise.toUpperCase().substring(noise.length()/2);
    System.out.println(explosion);
  }
}