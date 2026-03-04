import java.util.Scanner;
class Question4
{
    static int sum(int n)
    {
        int p,rev = 0;
        int i = 0;
        while(n > 0)
        {
            p = n%10;
            n = n/10;
            rev = rev*10 + p;
            i++;
        }
        return rev;
    }
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sum(n);
        System.out.print(b);
    }
}