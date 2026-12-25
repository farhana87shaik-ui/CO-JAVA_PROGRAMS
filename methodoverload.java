
class Overload
{
	void println(int x)
	{
		System.out.println(x);
	}
	void println(int x,int y)
	{
		System.out.println(x);
		System.out.println(y);
	}
		public static void main(String args[])
	{
			Overload d=new Overload();
				d.println(2);
			d.println(2,3);
	}

}

