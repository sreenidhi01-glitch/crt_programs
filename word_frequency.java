package cse;

import java.util.HashMap;

public class word_frequency {
public static void main(String[] args) {
	String sentence="java is fun and java is powerful";
	String []words=sentence.split(" ");
	HashMap<String,Integer>map=new HashMap<>();
	for(String word:words)
	{
		map.put(word,map.getOrDefault(word,0)+1);
	}
	System.out.println(map);
}
}
