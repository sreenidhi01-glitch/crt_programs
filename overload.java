package cse;

class test {
int add(int a,int b) {
	return a+b;
}
double add(double a,double b)
{
	return a+b;
}
int add(int a,int b,int c)
{
	return a+b+c;
}
}
public class overload{
	public static void main(String[] args) {
		test t=new test();
		System.out.println(t.add(2,3));
		System.out.println(t.add(5, 7));
		System.out.println(t.add(4, 5, 6));
	}
}

