import java.util.Scanner;
class GCD
{
public static void main(String[] args)
{
Scanner sc =new Scanner(System.in) ;
System.out.println("Enter the number");
int n = sc.nextInt();
int m = sc.nextInt();
int result = getdivisors(n,m);
int GCD = getGCD(n,m);


}

static int getdivisors(int p , int q)
{
int bigd = -9;
int i;


for(i = 1;i<=p && i<=q;i++)
{

if(p%i==0 && q%i==0)
{
System.out.println(i);

}


}

return i;
}
static int getGCD(int a , int b)
{
int bigd = -9;
int i = 1 ;
while( i>0)
{
if(i>bigd)
bigd = i;
}
return bigd;
}
}