package cse;

public class occurence {
public static void main(String args[]) {
	String text=" java programming ";
	int first=text.indexOf('g');
	int last=text.lastIndexOf('g');
	String text1="java is fun";
	String fullname="sree nidhi";
	String []parts=fullname.split(" ");
	String statement="sreenidhi";
	String sentence="java is powerful";
	System.out.println(sentence.toUpperCase());
	System.out.println("before:"+text+"'");
	System.out.println("after:"+text.trim()+"'");
	System.out.println("first:"+first+",last:"+last);
	System.out.println(text1.replace(" ", "-"));
	System.out.println("first:"+parts[0]+",last:"+parts[1]);
	System.out.println("reversed:");
	for(int i=statement.length()-1;i>=0;i--)
	{
		System.out.print(statement.charAt(i));
	}
}
}
