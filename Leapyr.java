import java.util.Scanner;
class Leapyr{
public static void main(String [] args)
{
System.out.println("Enter the year");
Scanner sc = new Scanner(System.in);
int yr = sc.nextInt();
if(yr%4==0 && yr%100 !=0 || yr%400==0)
System.out.println(yr+" is a leap year");
else
System.out.println(yr+"is a not leap year");
}
}



