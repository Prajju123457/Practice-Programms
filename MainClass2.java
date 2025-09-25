class Room
{
void displayRoom()
{
System.out.println("Room is in the House");
}
}

class House
{
Room r;
House()
{
r = new Room();
}
void live()
{
r.displayRoom();
System.out.println("House has a beautiful room");
}
}
class MainClass2
{
public static void main(String[] args)
{
House h1 = new House();
House h2 = new House();
House h3 = new House();

h1.live();
h2.live();
h3.live();
}
}