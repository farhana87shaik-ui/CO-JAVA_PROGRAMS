class Calculation
{
	int k=40;
	
void add()
{
int x=20;
int y=30;
int z=x+y;


}
void sub()
{
int a=30;
int b=20;
int c=a-b;
System.out.println(c);


}
}
class DisplayCalculation
{
public static void main(String args[])
{
	int z=40;
Calculation c=new Calculation();
System.out.println(c.k);

c.add();
c.sub();
System.out.println(z);
}
}





