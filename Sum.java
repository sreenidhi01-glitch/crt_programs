package cse;
class Sum{
public static void main(String args[])
{
int rem,sum=0;
System.out.println("enter a number to get sum:");
int n=12345;
while(n!=0)
{
rem=n%10;
sum=sum+rem;
n=n/10;
}
System.out.println("The sum is:"+sum);
}
}