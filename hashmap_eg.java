package cse;

import java.util.HashMap;

public class hashmap_eg {
public static void main(String[] args) {
	HashMap<String,String> map=new HashMap<>();
	map.put("India","NewDelhi");
	map.put("Srilanka","Columbo");
	map.put("China","Beijing");
	map.put("Nepal","katmandu");
	System.out.println(map.get("India"));
}
}
