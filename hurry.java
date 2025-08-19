package cse;
public class hurry {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="dsfdgdsfhHgh";
		int upper=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)>'A' && str.charAt(i)< 'Z') {
				upper++;
		}

	}
		System.out.println("uppercase:"+upper);
	}


}