import java.util.Scanner;
class Diffbetween
{
	public static void main(String[] ar)
{
Scanner sc = new Scanner(System.in) ;
System.out.println("Enter the number");
int n = sc.nextInt();
int max = -9 , min = 9;
do{
int d = n%10;
if(d>max)
max = d;
if(d<min) 
min = d;
n = n/10;
}while(n!=0);
System.out.println((max-min)+"Differnce is") ;
}
}