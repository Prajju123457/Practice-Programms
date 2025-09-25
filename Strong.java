import java.util.Scanner;
class Strong
{
public static void main(String[] arfs)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
boolean rs = isStrong(n);
if (rs)
System.out.println(n+"is a strong");
else
System.out.println(n+"is not a strong");
}
static boolean isStrong(int x)
{
int sum =0,t = x;
do{
int d = x%10;
sum = sum + isFact(d);
x = x/10;
}while(x!=0);
return sum == t;
}
static int isFact(int y)
{
int fact = 1;
while(y>1){
fact = fact*y;
y--;
}
return fact;
}

}