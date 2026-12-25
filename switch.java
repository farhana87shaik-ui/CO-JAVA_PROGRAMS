public class Switch_Statement{
  public static void main(String[]args)
  {
    char colour='b';
    switch(colour){
      case 'r':{
        System.out.println("red");

      }
      case 'b':{
        System.out.println("blue");
      }
      default:{
        System.out.println("invalid colour");
      }

    }
  }
}