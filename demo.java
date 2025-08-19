package cse;
class demo{
public static void main(String args[])
{
int rem,sum=0;
int n=12345;
while(n!=0)
{
rem=n%10;
sum=sum+rem;
n=n/10;
}
System.out.println("The sum of is:"+sum);
}
}