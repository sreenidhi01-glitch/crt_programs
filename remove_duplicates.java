package cse;
import java.util.Arrays;
public class remove_duplicates {
public static void main(String[] args) {
	int arr[]= {1,2,3,4,2,5};
	Arrays.sort(arr);
	int temp[]=new int[arr.length];
	int j=0;
	for(int i=0;i<arr.length-1;i++)
	{
		if(arr[i]!=arr[i+1])
		{
			temp[j++]=arr[i];
		}
	}
	temp[j++]=arr[arr.length-1];
	int []result=Arrays.copyOf(temp, j);
	System.out.println(Arrays.toString(result));
}
}
