abstract class Pen
{
    abstract public void write();
    abstract public void refill();
}
class Fountai_pen extends Pen
{
    public void write()
    {
        System.out.println("i can write");
        //return 0;
    }
    public void refill()
    {
        System.out.println("then i have to refill it");
        //return 0;
    }
    public void change_Nib()
    {
        System.out.println("this is a different type of pen");
        //return 0;
    }
}
class Project34
{
    public static void main(String[] arr)
    {
        Fountai_pen a = new Fountai_pen();
        a.write();
        a.refill();
        a.change_Nib();
    }
}