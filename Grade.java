import java.util.Scanner;
class Grade{
public static void main(String [] args) {
int s1,s2,s3,s4;
Scanner sc = new Scanner(System.in);
	System.out.println("Enter the 4 subject marks");
s1 = sc.nextInt();
s2 = sc.nextInt();
s3 = sc.nextInt();
s4 = sc.nextInt();

if((s1<0 || s1>100) || (s2<0 || s2>100) || (s3<0 || s3>100) || (s4<0 || s4>100))
System.out.println("Enter marks between 1 to 100");
else if(( s1>=0 && s1 <=35) || (s2>=0 && s2 <= 35 ) || (s3>=0 && s3 <= 35)  || (s4>=0 || s4 <= 35))
System.out.println("Fail");
else if((s1 > 35 || s1 <= 40) || (s2 > 35  || s2 <= 40) || (s3 > 35 || s3 <= 40) || (s4 > 35  || s4 <= 40))
System.out.println("Just pass");
else if((s1 > 40 || s1 <= 60) || (s2 > 40  || s2 <= 60) || (s3 > 40 || s3 <= 60) || (s4 > 40  || s4 <= 60))
System.out.println("Second class");
else if((s1 > 60 || s1 < 90) || (s2 > 60 || s2 < 90) || (s3 > 60 || s3 < 90) || (s4 > 60  || s4 < 90))
System.out.println("First class");
else if((s1>=90 || s1<=100) || (s2 >= 90 || s2<=100) || (s3>=90 || s3<=100) || (s4>=90 || s4<=100))
System.out.println("Distinction");

}
}