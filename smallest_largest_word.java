package cse;

public class smallest_largest_word {
public static void main(String[] args) {
	String Sentence="java is a powerful programming language";
	String words[]=Sentence.split(" ");
	String smallest=words[0];
	String largest=words[0];
	for(String word:words)
	{
		if(words.length<smallest.length())
		{
			smallest=word;
		}
		if(word.length()>largest.length())
		{
			largest=word;
		}
	}
	System.out.println("smallestword:"+smallest);
	System.out.println("largestword:"+largest);
}
}
