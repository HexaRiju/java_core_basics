import java.util.Scanner;
class Project12
{
    public static void main(String arr[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the name of the website - ");
        String ch=sc.nextLine();
        boolean a=ch.endsWith("com");
        boolean b=ch.endsWith("org");
        boolean c=ch.endsWith("in");
        if(a)
        {
            System.out.println("this is a commertial website");
        }
        else if(b)
        {
            System.out.println("this is a organijation website");
        }
        else if(c)
        {
            System.out.println("this is a indian website");
        }

    }
}