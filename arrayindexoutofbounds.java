public class ArrayStoreException{
  public static void main(String[]args){
    try{
      int[] k={10,20,30};
      System.out.println(k[0]);
      System.out.println(k[3]);
      
    }
    catch(ArrayIndexOutOfBoundsException e)
    {
      System.out.println(e);
    }
   
  }
}