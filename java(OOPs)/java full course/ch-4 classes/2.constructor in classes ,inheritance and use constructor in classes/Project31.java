class Cylinder
{
   private int hight;
   private int radius;
    public Cylinder(int h,int r)
    {
        hight = h;
        radius = r;
    }
    public int getHight()
    {
        return hight;
    }
    public int getRadius()
    {
        return radius;
    }
}
class Project31
{
    public static void main(String[] arr)
    {
        Cylinder hoho = new Cylinder(12,3);
        System.out.println(hoho.getHight());
        System.out.println(hoho.getRadius());
    }
}