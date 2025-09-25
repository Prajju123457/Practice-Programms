import java.util.Scanner;
class Marks
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the marks:");
int m1 = sc.nextInt();
int m2 = sc.nextInt();
int m3 = sc.nextInt();
int m4 = sc.nextInt();
System.out.println("Enter the marks:");
if((m1<0||m1>100) || (m2<0 || m2>100) || (m3<0 || m3>100) || (m4<0) || (m4>100))
System.out.println("Marks invalid");
else if
System.out.println("");


// for sub1

if((m1>=90 && m1<=100))
System.out.println("Distinction");
else if((m1>=60 && m1<90))
System.out.println("First class");
else if((m1>=40 && m1<60))
System.out.println("Second class");
else if((m1>=35 && m1<40))
System.out.println("Just pass");
else 
System.out.println("Fail");

// for sub2

if((m2>=90 && m2<=100))
System.out.println("Distinction");
else if((m2>=60 && m2<90))
System.out.println("First class");
else if((m2>=40 && m2<60))
System.out.println("Second class");
else if((m2>=35 && m2<40))
System.out.println("Just pass");
else 
System.out.println("Fail");

// for sub3

if((m3>=90 && m3<=100))
System.out.println("Distinction");
else if((m3>=60 && m3<90))
System.out.println("First class");
else if((m3>=40 && m3<60))
System.out.println("Second class");
else if((m3>=35 && m3<40))
System.out.println("Just pass");
else 
System.out.println("Fail");

//for sub4

if((m4>=90 && m4<=100))
System.out.println("Distinction");
else if((m4>=60 && m4<90))
System.out.println("First class");
else if((m4>=40 && m4<60))
System.out.println("Second class");
else if((m4>=35 && m4<40))
System.out.println("Just pass");
else 
System.out.println("Fail");





}
}