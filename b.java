class Demo3
{
int i=1;
int j=2;
void fun1()
	{
	i=1+1;
	j=j+2;
	System.out.println(i);
	System.out.println(j);
	}
public static void main(String args[])
	{
	Demo3 d3=new Demo3();
	System.out.println(d3.i);
	System.out.println(d3.j);
	d3.fun1(); 
	}
}
