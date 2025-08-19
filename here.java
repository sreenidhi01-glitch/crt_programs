package cse;
import java.util.Arrays;
public class here {
			public static void move(int[] arr) {
				Arrays.sort(arr);
			}
			public static void main(String[] args) 
			{
				int a[]= {-1,2,-3,4,5,-6,7,-8,9};
				move(a);
				for(int e:a)
				    System.out.print(e+ ",");
				int ar[]= {10,65,88,-55,20,-10};
				move(ar);
				for(int ex:ar)
				    System.out.println(ex+ ",");}
		}



