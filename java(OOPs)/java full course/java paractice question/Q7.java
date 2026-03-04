import java.util.Scanner;
class Question7
{
    static void range(int a , int y)
    {
        int i = 0;
        while(a<=y)
        {
            boolean b = false;
            int k = a;
            while(k > 0)
            {
                k = k/10;
                ++i;
            }
            k = a;
            int p = 0;
            int q = 1;
            int sum = 0;
            while(k > 0)
            {
                p = k%10;
                for(int j=1;j<=i;j++)
                {
                    q = q*p;
                }
                sum = sum + q;
                q = 1;
                k = k/10;
            }
            b = (sum == a);
            if(b)
            {
                System.out.println(sum);
            }
            a++;
            i = 0;
        }
    }
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int a , y;
        a = sc.nextInt();
        y = sc.nextInt();
        range(a , y); 
    }
}