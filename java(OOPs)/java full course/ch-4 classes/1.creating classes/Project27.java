class Hoho
{
    int salary;
    String name;
    public int get_salary()
    {
        return salary;
    }
    public String get_name()
    {
        return name;
    }
}
class Project27
{
    public static void main(String[] arr)
    {
        Hoho dev = new Hoho();
        dev.salary=100000;
        dev.name="Debojyoti Bhattacharyya";
        System.out.println(dev.get_salary());
        System.out.println(dev.get_name());
    }
}