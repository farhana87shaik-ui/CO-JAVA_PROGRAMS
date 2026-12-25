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
class Car extends Vechicle{
  int engine;
  void displaycardetails(){
    System.out.println("Engine:"+engine);
  }

}
public class Main{
  public static void main(String[] args){
    Car b1=new Car();
    b1.speed=120;
    b1.engine=170;
    b1.displaycardetails();
    b1.displaydetails();
    {
      System.out.println();
    }
    Bike bike=new Bike();
    bike.speed=130;
   
    bike.mirrors=2;
   {
    System.out.println();
   }
   
  
    bike.displaybikedetails();
    bike.displaydetails();

  }
}