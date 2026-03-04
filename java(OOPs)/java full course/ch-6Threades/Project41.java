class New1 extends Thread
{
    public void run()
    {

        int i = 0;
        while(i<40)
        {
            System.out.println("this is thread 1");
            i++;
        }
    }
}
class New2 extends Thread
{
    public void run()
    {
        int i = 0;
        while(i<40)
        {
            System.out.println("this is thread 2");
            i++;
        }
    }
}
class Project41 
{
    public static void main (String [] arr)
    {
        New1 t1 = new New1();
        New2 t2 = new New2();
        t1.start();
        try
        {
            t1.join();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        t2.start();
    }
}