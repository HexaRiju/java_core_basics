// interreupted meathode.
class New1 extends Thread
{
    public void run()
    {

        int i = 0;
        while(i<500)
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
        while(true)
        {
            System.out.println("this is thread 2");
            try
            {
                Thread.sleep(445);   // stop t2 for 445 millisecond.
            }
            catch(Exception e)
            {
                e.printStackTrace();
            }
            i++;
        }
    }
}
class Project42
{
    public static void main (String [] arr)
    {
        New1 t1 = new New1();
        New2 t2 = new New2();
        t1.start();
        t2.start();
    }
}