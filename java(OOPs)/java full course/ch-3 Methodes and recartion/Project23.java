import java.util.Scanner;
class Project23
{
    public static int fibo(int n)
    {
        int f1=0,f2=1;
        int f=0;
        for(int i=1;i<=n;i++)
        {
            f=f2+f1;
            f1=f2;
            f2=f;
        }
        return f;
    }
    public static void main (String [] arr)
    {
        Scanner sc=new Scanner(System . in);
        int c=sc.nextInt();
        System.out.print(fibo(c));
    }
}