import java.util.Scanner;
class square
{
    double side;
    double area;
    double peremeter;
    public double Side()
    {
        return side;
    }
    public double Area()
    {
        area=side*side;
        return area;
    }
    public double Peremeter()
    {
        peremeter = 4*side;
        return peremeter;
    }
}
class Project28
{
    public static void main(String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        Square s = new Square();
        s.side=sc.nextDouble();
        System.out.println(s.Side());
        System.out.println(s.Area());
        System.out.println(s.Peremeter());
    }
}