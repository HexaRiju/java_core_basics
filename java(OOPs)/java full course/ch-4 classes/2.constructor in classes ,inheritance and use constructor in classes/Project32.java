// in this all code concept like inheritance,constractor in inheritance.
class Ben10
{
    public Ben10()
    {
        System.out.println("the master of the omnitrix");
    }
    public void hero()
    {
        System.out.println("he is a hero");
    }
}
class Master_control extends Ben10
{
    public Master_control (int a)
    {
        System.out.println("access the master control at the age of " +a+ " years");
    }
}
class Aliens extends Master_control
{
    public Aliens (int a ,int b)
    {
        super(a);
        System.out.println("he has the control of "+b+ "number of aliens");
    }
}
class Ben10_thousand extends Aliens
{
    public Ben10_thousand(int a,int b,int c)
    {
        super(a,b);
        System.out.println("he completly kill Vilgags in this time his age is "+c);
    }
}
class Project32
{
    public static void main(String[] arr)
    {
        Ben10_thousand x = new Ben10_thousand(10,10000000,20);
        x.hero();
    }
}
