package cse;

public class only_digits_check {
public static void main(String[] args) {
	String str="12345";
	boolean onlyDigits=true;
	for(int i=0;i<str.length();i++)
	{
		if(! Character.isDigit(str.charAt(i)))
		{
			onlyDigits=false;
			break;
		}
	}
	if(onlyDigits)
	{
		System.out.println("only digits");
	}
	else
	{
		System.out.println("contains non_digit character");
	}
}
}
