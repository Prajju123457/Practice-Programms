class Mobile
{
public static void main(String[] arg)
{
Battery b = new Battery();
System.out.println("The capacity of the battery in this mobile is " + b.capacity);
}
}
class Battery
{
int capacity = 5000;
}