class Vechicle{
  int speed;
  void displaydetails(){
    System.out.println("Speed:"+speed);

  }
}
class Bike extends Vechicle{
  int mirrors;
  void displaybikedetails(){
    System.out.println("Mirrors:"+mirrors);
  }
}
class Electriccar extends Bike{
  int batterycapacity;
  void displaydetails(){
    System.out.println("Batterycapacity:"+batterycapacity);
  }

}
public class Main{
  public static void main(String[] args){
    Electriccar b1=new Electriccar();
    b1.speed=120;
    b1.mirrors=2;
    b1.batterycapacity=170;
    b1.displaybikedetails();
   
    b1.displaydetails();

  }
}