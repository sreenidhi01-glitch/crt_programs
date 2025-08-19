package cse;

import java.util.Arrays;

public class sort_characters {
public static void main(String[] args) {
	String str="java";
	char []chars=str.toCharArray();
	Arrays.sort(chars);
	String sorted=new String(chars);
	System.out.println(sorted);
}
}
