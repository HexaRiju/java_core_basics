import java.util.Scanner;
class Project22
{
    public static int sum(int n)
    {
        if(n==0)
        {
            return 0;
        }
        else 
        {
            return n + sum(n-1);
        }
    }
    public static void main(String arr[])
    {
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        int c=0;
        c=sum(n);
        System.out.print(c);   
    }
}