class Additiion
{
void sum(int q,int b);
{
Sysyem.out.println(q+b);
}
void sum(int q,int b,int c);
{
System.out.println(q+b+c);
}
}
public class MethodOverLoading
{
public static void main(String[]args)
{
Addition obj = new Addition();
obj.sum(20,30);
obj.sum(20,10,33);
}
}
