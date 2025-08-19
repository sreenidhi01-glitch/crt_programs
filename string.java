package cse;

public class string {
public static void main(String args[]) {
	String name="sreenidhi";
	String email="nidhi@gmail.com";
	String domain=email.substring(email.indexOf("@")+1);
	String store_user_name="nidhi";
	String input_user_name="nidhi";
	String sentence="java programming is fun";
	char first=name.charAt(0);
	char last=name.charAt(name.length()-1);
	System.out.println("length:"+name.length());
	System.out.println("first:"+first+",last:"+last);
	System.out.println("domain:"+domain);
	if(store_user_name.equalsIgnoreCase(input_user_name))
	{
		System.out.println("login successfull");
	}
	else
	{
		System.out.println("invalid username");
	}
	System.out.println(sentence.contains("programming"));
}
}
