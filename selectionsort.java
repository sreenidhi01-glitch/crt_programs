package cse;
public class selectionsort {
public static void main(String[] args) {
	int arr[]= {64,25,12,22,11};
	System.out.println("original array:");
	printArray(arr);
	selectsort(arr);
	System.out.println("\n sorted array");
	printArray(arr);
}	
public static void selectsort(int[] arr) {
	int n=arr.length;
	for(int i=0;i<n-1;i++)
	{
		int minIndex=i;
		for(int j=i+1;j<n;j++)
		{
			if(arr[j]<arr[minIndex])
			{
				minIndex=j;
			}
		}
		int temp=arr[minIndex];
		arr[minIndex]=arr[i];
		arr[i]=temp;
	}
}
public static void printArray(int[] arr) {
		for(int num1:arr)
		{
			System.out.println(num1+" ");
		}
		System.out.println();
}
}