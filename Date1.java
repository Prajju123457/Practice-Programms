import java.util.Scanner;
class Date1
{
public static void main(String []args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the date DD-MM-YYYY");
int D = sc.nextInt();
int M = sc.nextInt();
int Y = sc.nextInt();
if(D<1 || D>31 || M<1 || M>12 || Y<1)
System.out.println("Invalid Date");
else if((M==4 || M == 6 || M ==9 || M==12 || Y<1)
System.out.println("Invalid");
else if(M == 2 && D > 29)
System.out.println("Invalid");
else if(!(Y%4 == 0 && Y%100! = 0 || Y %400 == 0) && M==2 && D>28)
System.out.println("Invalid");
else 
System.out.println(D+"-"+M+"-"+y+" is valid");
}
}