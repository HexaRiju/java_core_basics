import java.util.Scanner;
class Project21
{
    public static void sum(int a)
    {
        int m=0;
        for(int i=1;i<=10;i++)
        {
            System.out.println(m=i*a);
        }
    }
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the valu =");
        int x=sc.nextInt();
        sum(x);
    }
}