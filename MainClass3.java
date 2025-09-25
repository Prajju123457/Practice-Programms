class Room
{
void roomInfo()
{
System.out.println("Room Object Created");
}
}
class House
{
Room room;
House()
{
room = new Room();
}
void houseInfo()
{
room.roomInfo();
System.out.println("House Object created");
}
}
class MainClass3
{
public static void main(String[] args)
{
House h1 = new House();
House h2 = new House();
House h3 = new House();



h1.houseInfo();
h2.houseInfo();
h3.houseInfo();
h2 = null;

}
}