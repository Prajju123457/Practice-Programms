class MainOperation
{
public static void main(String[] args)
{
Operation op = new Operation();
op.n = 2896;

System.out.println("No of digits "+op.count());
System.out.println("Sum of digits "+op.sum());
System.out.println("Product of digits "+op.prod());
System.out.println("Average of digits "+op.avg());
System.out.println("Big digit is "+op.big());
System.out.println("Small digits is "+op.small());
}
}
class Operation
{
int n;
int count()
{
int count=0,temp=n;
do{
count = count+1;
temp = temp/10;
}while(temp!=0);
return count;
}
int sum()
{
int sum = 0,temp = n;
while(temp!=0)
{
int d = temp%10;
sum = sum+d;
temp = temp/10;
}
return sum;
}
int prod()
{
int prod=1,temp = n;

do{
int d = temp % 10;
prod = prod * d;
temp = temp/10;
}while(temp!=0);
return prod;
}
double avg()
{
return (double)sum()/count();
}
int big()
{
int big = -9,temp = n;
do{
int d = temp %10;
if(d>big)
big = d;
temp = temp/10;
}while(temp!=0);
return big;
}
int small()
{
int small = 9,temp=n;
do{
int d = temp%10;
if(d<small)
small = d;
temp = temp/10;
}while(temp!=0);
return small;
}
}