class Engine
{
String type;
int cc;
int noOfCyn;

Engine(String type , int cc , int noOfCyn)
{
this.type = type;
this.cc = cc;
this.noOfCyn = noOfCyn;
}

void engineDetails()
{
System.out.println("The type is"+this.type);
System.out.println("The cc is"+this.cc);
System.out.println("The number of cylinders is"+this.noOfCyn);
}
}

class Car
{
String brand;
String color;
int price;
Engine engine;

Car(String brand , String color , int price , Engine engine)
{
this.brand = brand ; 
this.color = color;
this.price = price;
this.engine = engine;
}

void carDetails()
{
System.out.println("The brand is"+this.brand);
System.out.println("The color is"+this.color);
System.out.println("The price is"+this.price);
}
}
class MainClass
{
public static void main(String[] args)
{
Engine e = new Engine("petrol" , 5000 , 4);
Car c = new Car("audi" , "black" , 111234 , e);
c.carDetails();
c.engine.engineDetails();
}
}