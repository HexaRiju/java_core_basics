class Monkey
{
    void jump()
    {
        System.out.println("jumping...");
    }
    void bilte()
    {
        System.out.println("bite..");
    }
}
interface Bite_animal
{
    void eating();
    void sleeping();
}
class Human extends Monkey implements Bite_animal
{
    public void speaK()
    {
        System.out.println("speak");
    }
    public void eating()
    {
        System.out.println("eating");
    }
    public void sleeping()
    {
        System.out.println("sleeping");
    }
}
class Project35
{
    public static void main(String[] arr)
    {
        Human h = new Human();
        h.eating();
        h.sleeping();
        h.speaK();
        h.bilte();
        h.jump();
    }
}