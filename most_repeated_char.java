package cse;

public class most_repeated_char {
public static void main(String[] args) {
	String str="success";
	char []chars=str.toCharArray();
	int maxcount=0;
	char mostrepeated=' ';
	for(char c:chars){
		int count=0;
		for(char d:chars){
			if(c==d)count++;
			}
			if(count>maxcount)
			{
				maxcount=count;
				mostrepeated=c;
			}
		}
		System.out.println("most repeated:"+mostrepeated+"("+maxcount+"times)");
	}
}
