import java.util.Scanner;
class Project25
{
    public static int pattern (int n)
    {
        if(n==0)
        {
            return 0;
        }
        else
        {
            for(int i=1;i<=n;i++)
            {
                System.out.print(" * ");
            }
            System.out.print("\n");  
            return pattern (n-1);
        }
    }
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern(n);
    }
}