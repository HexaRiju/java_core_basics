import java.util.Scanner;
class Question6
{
    static boolean armstrong_number(int n)
    {
        boolean b = false;
        int sum = 0;
        int i = 0;
        int k = n;
        //int m = 0;
        while(n > 0)
        {
            n = n/10;
            ++i;
        }
        //System.out.println(m); for chaking purpas.
        n = k;
        int q = 1;
        int p = 0;
        while(n > 0)
        {
            p = n%10;
            for(int j=1;j<=i;j++)// as i dont know the power function in java .
            {
              q = q*p;
            }
            //System.out.println(q);
            sum = sum + q;
            q = 1;
            n = n/10;
        }
        b = (sum == k);
        return b;
    }
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //System.out.print(armstrong_number(n));
        if(armstrong_number(n))
        {
            System.out.print("this is a Armstrong number");
        }
        else
        {
            System.out.print("this is not a Armstrong number");
        }
    }
}
