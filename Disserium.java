import java.util.Scanner;
class Disserium{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number");
int n = sc.nextInt();
boolean res = isDisserium(n);
if(res)
System.out.println(n+" is a Disserium");
else
System.out.println(n+"is not a disserium");
}

static boolean isDisserium(int x)
{
int count = countDigits(x);
int sum = 0,t = x;
do{
int d = x%10;
sum = sum + getPow(d , count);
count--;
x = x/10;
}while(x!=0);
return (sum == t);
}

static int countDigits(int y)
{
int count = 0;
do{
count++;
y = y/10;
}while(y!=0);
return count;
}
static int getPow(int c , int p)
{
int prod=1;
while(p>0)
{
prod = prod *c;
p--;
}
return prod;
}
}