import java.util.Scanner;
class Project11
{
    public static void main(String arr[])
    {
        System.out.println("give our number in 5 subjects");
        Scanner sc=new Scanner(System.in);
        System.out.println("first subject==");
        double a=sc.nextDouble();
        System.out.println("second subject==");
        double b=sc.nextDouble();
        System.out.println("third subject==");
        double c=sc.nextDouble();
        System.out.println("forth subject==");
        double d=sc.nextDouble();
        System.out.println("fifth subject==");
        double e=sc.nextDouble();
        double sum=a+b+c+d+e;
        double per=(sum/500)*100;
        System.out.println("the persentage is=");
        System.out.println(per);
        boolean marks=(a>=33&&b>=33&&c>=33&&d>=33&&e>=33);
        if(marks)
        {
            if(per>=40)
            {
                System.out.println("pass");
            }
            else
            {
                System.out.println("fail");
            }
        }
        else
        {
            System.out.println("fail");
        }
    }
}