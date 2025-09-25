import java.util.Scanner;
class Grade2{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the marks:");
int s1 = sc.nextInt();
int s2 = sc.nextInt();
int s3 = sc.nextInt();
int s4 = sc.nextInt();
if(s1<0 || s1>100 || s2<0 || s2>100 || s3<0 || s3>100 || s4<0 || s4>100)
System.out.println("Enter valid marks");
else if(s1>90 && s2>90 && s3>90 && s4>90)
System.out.println("Distinction");
else if(s1>60 && s2>60 && s3>60 && s4>60)
System.out.println("First grade");
else if(s1>40 && s2>40 && s3>40 && s4>40)
System.out.println("Second Grade");
else if(s1>35 && s2>35 && s3>35 && s4>35)
System.out.println("Just pass");
else
System.out.println("Fail");
}
}