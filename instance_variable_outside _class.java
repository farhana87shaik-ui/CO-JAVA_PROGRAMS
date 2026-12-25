class InstanceVariableOutsideOfClass
{
String animal="giraffi";
String colour="yellow";
float height=7.9;
}
class Flower
{ 
String name="lily";
String colour="white";
int numberOfFlowers=7;
}
class Things
{
String name="bat";
String UsedFor="playing cricket";
}
class A
{
public static void main(String[]args)
{
InstanceVariableOutsideOfClass f1 = new.InstanceVariableOutsideOfClass();
 System.out.println(f1.animal);
 System.out.println(f1.colour);
 System.out.println(f1.height);
 
 Flower v1 = new Flower();
 
 System.out.println(v1.name);
 System.out.println(v1.colour);
 
 }
 }
 
 
 


