import java.util.Scanner;
class ThreeDig
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter 3 digit number");
int n = sc.nextInt();
if(n>99 && n<1000 || n<-99 && n>-1000)
System.out.println(n+" is a three digit");
else
System.out.println(n+" is a  not three digit");

}
}