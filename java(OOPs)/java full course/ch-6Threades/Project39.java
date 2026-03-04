class My_thread extends Thread
{
    public My_thread(String name)
    {
        super(name);
    }
}
class Project39
{
    public static void main (String [] arr)
    {
        My_thread t = new My_thread("Debojyoti");
        System.out.println("the name is "+t.getName());
        System.out.println("the id is "+t.getId());
    }
}