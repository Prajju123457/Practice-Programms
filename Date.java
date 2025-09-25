import java.util.Scanner;
class Date
{
public static void main(String []args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the date DD-MM-YYYY");
int D = sc.nextInt();
int M = sc.nextInt();
int Y = sc.nextInt();
if(D > 0 && D<=31 && (M==01 || M == 03 || M == 05 || M == 07 || M == 8 || M == 10 || M == 12))
System.out.println(D+"-"+M+"-"+Y+"Date is valid");
else if (D > 0 && D<31 && (M == 04 || M == 06 || M == 9 || M == 11))
System.out.println("Date is valid");
else if (Y%4==0 && Y%100 !=0 || Y%400==0)

System.out.println("Date is valid");
else
System.out.println("Date is invalid");
}
}