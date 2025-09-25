class Carinfo
{
String bname;
int price;
String color;
int capacity;
void carInfo()
{
System.out.println("Here is the car details");
System.out.println("The brand of the car is "+bname);
System.out.println("The price of the car is "+price);
System.out.println("The color of the car is "+color);
System.out.println("The capacity of the car is "+capacity);
System.out.println("----------------------");
}
}
class Car
{
public static void main(String[] args)
{
Carinfo c1 = new Carinfo();
c1.bname = "Ford";
c1.price = 123456;
c1.color = "White";
c1.capacity = 2;
Carinfo c2 = new Carinfo();
c2.bname = "Lord Omni";
c2.price = 500000;
c2.color = "White";
c2.capacity = 7;
Carinfo c3 = new Carinfo();
c3.bname = "Eeco";
c3.price = 600000;
c3.color = "Grey";
c3.capacity = 7;
c1.carInfo();
c2.carInfo();
c3.carInfo();
}
}