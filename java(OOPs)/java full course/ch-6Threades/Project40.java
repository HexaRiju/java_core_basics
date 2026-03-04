class New1 extends Thread
{
    public void run()
    {

        int i = 0;
        while(true)
        {
            System.out.println("this is thread 1");
            i++;
        }
    }
}class New2 extends Thread
{
    public void run()
    {

        int i = 0;
        while(true)
        {
            System.out.println("this is thread 2");
            i++;
        }
    }
}class New3 extends Thread
{
    public void run()
    {

        int i = 0;
        while(true)
        {
            System.out.println("this is thread 3");
            i++;
        }
    }
}
class Project40
{
    public static void main (String [] arr)
    {
        New1 t1 = new New1();
        New2 t2 = new New2();
        New3 t3 = new New3();
        t3.setPriority(Thread.MAX_PRIORITY);
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.start();
        t3.start();
    }
}