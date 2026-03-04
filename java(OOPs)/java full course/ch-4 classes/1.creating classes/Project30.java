import java.util.Scanner;//using setter and gatter.
class Cylinder
{
    private int hight;
    private int radius;
    public int getHight()
    {
        return hight;
    }
    public void setHight(int h)
    {
        this.hight = h;
    }
    public void setRadius(int r)
    {
        this.radius = r;
    }
    public int getRadius()
    {
        return radius;
    }
}
class Project30
{
    public static void main(String[] arr)
    {
        Cylinder area = new Cylinder();
        area.setHight(12);
        area.setRadius(3);
        System.out.println("the area of the cylinder "+(3.14*area.getRadius()*area.getRadius()*area.getHight()));
    
    }
}