import java.util.Scanner;
class Mainclock
{
public static void main(String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the hour and minute");
double hour = sc.nextDouble();
double min = sc.nextDouble();
double hangle = hour*30 + min*0.5;
double mangle = min*6;
double angle = hangle-mangle;
if (angle<0)
 angle=angle*-1;
if (angle>180)
 angle = 360-angle;
System.out.println("Least angle between the hr  : "+hour+"and the min is "+min+" is: "+angle);



}
}