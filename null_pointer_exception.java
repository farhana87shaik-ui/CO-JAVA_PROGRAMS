

public class NullPointer{
  public static void main(String []args){
   try{
    String name=null;
   
    System.out.println(name.length());

   }
   catch(NullPointerException e){
    System.out.println(e);

   }
   String colour="yellow";
   System.out.println(colour.length());
   
  }
}