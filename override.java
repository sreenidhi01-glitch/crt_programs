package cse;
class animal
{
	void sound()
	{
		System.out.println("animals make sounds");
	}
}
class dog extends animal
{
	void sound()
	{
		System.out.println("dog barks");
	}
}
public class override {
	public static void main(String[] args) {
		animal a=new dog();
		a.sound();
	}
}
