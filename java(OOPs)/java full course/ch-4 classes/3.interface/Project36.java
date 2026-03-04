interface Telephone // polymorphisom.
{
    void ring();
    void lift();
    void disconnect();
}
class Smart_phone implements Telephone
{
    public void ring()
    {
        System.out.println("ring...");
    }
    public void lift()
    {
        System.out.println("lift");
    }
    public void disconnect()
    {
        System.out.println("disconnect");
    }
    public void camara()
    {
        System.out.println("take picture");
    }
}
class Project36
{
    public static void main(String[] arr)
    {
        Telephone t = new Smart_phone();
        //t.camara();
        t.ring();
    }
}