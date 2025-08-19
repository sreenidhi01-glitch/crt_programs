package cse;

public class count_vowel {
public static void main(String[] args) {
	String word="education".toLowerCase();
				int count=0;
		for(int i=0;i<word.length();i++)
		{
			char ch=word.charAt(i);
			if("aeiou".indexOf(ch)!=-1)
			{
				count++;
			}
		}
			System.out.println("vowels:"+count);
}
}
