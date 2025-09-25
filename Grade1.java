import java.util.Scanner;
class Grade1{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter 4 subject marks");
int m1 = sc.nextInt();
int m2 = sc.nextInt();
int m3 = sc.nextInt();
int m4 = sc.nextInt();
if((m1<0 && m1>100) || (m2<0 && m2>100) || (m3<0 && m3>100) || (m4<0 && m4>100))
System.out.println("Enter the valid marks");
else if((m1 > 89 && m1<=100) && (m2 > 89 && m2<=100) && (m3 > 89 && m3<=100) && (m4 > 89 && m4<=100))
System.out.println("distinction");
else if((m1 > 59 && m1 < 90) && (m2 > 59 && m2 < 90) && (m3 > 59 && m3 < 90) && (m4 > 59 && m4 < 90))
System.out.println("First class");
else if((m1 > 39 && m1 < 60) && (m2 > 39 && m2 < 60) && (m3 > 39 && m3 < 60) && (m4 > 39 && m4 < 60))
System.out.println("Second class");
else if((m1 > 34 && m1 < 40) && (m2 > 34 && m2 < 40) && (m3 > 34 && m3 < 40) && (m4 > 34 && m4 < 40))
System.out.println("Just pass");
else
System.out.println("Fail");
}}