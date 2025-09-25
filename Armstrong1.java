import java.util.Scanner;
class Armstrong1
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
boolean res = isArmstrong(n);
if(res)
System.out.println(res+" is a Armstrong number");
else
System.out.println(res+" is not a Armstrong number");
}
static boolean isArmstrong(int x)
{
int ct = isCount(x);
int sum = 0 , t = x;
do{
int d = x%10;
sum = sum +getPow(d,ct);
x = x/10;
}while(x!=0);
return sum == t;
}
static int isCount(int y)
{
int count = 0;
do{
count++;
y = y/10;
}while(y!=0);
return count;
}
static int getPow(int n , int P)
{
int product = 1;
while(P>0){

product = product * n;
P--;

}
return product;
}

}