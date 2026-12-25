class This
{
int a;
int b;
int c;

void operators(int a,int b,int c)
{
this.a=a;
this.b=b;
this.c=c;
}

void print();
{
System.out.println(a);
System.out.println(a+c);
System.out.println(a-a);
}
public static void main(String[]args)
{
This t1=new This();
t1.operators(100,68,97);
t1.print();
}
}