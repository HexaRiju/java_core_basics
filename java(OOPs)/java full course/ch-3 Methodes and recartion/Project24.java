import java.util.Scanner;
class Project24
{
    public static int fibo(int n)
    {
         if(n==0)
         {
            return 0;
         }
         else if(n==1)
         {
            return 1;
         }
         else
         {
            return fibo(n-1) + fibo(n-2);
         }
    }
    public static void main (String [] arr)
    {
        Scanner sc=new Scanner(System . in);
        int c=sc.nextInt();
        System.out.print(fibo(c));
    }
}