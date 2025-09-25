import java.util.Scanner;
class Vowel{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the Alphabets");
char alpha = sc.next().charAt(0);
switch(alpha){
case 'A':
case 'E':
case'I':
case'O':
case'a':
case'e':
case'i':
case'o':
case'u':
case'U':System.out.println("Vowel");break;
default:System.out.println("Not a vowel");
}
}
}