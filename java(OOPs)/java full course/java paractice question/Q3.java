import java.util.Scanner;
class Question3
{
    static int sum(int n)
    {
        int p,sum = 0;
        int i = 0;
        while(n > 0)
        {
            p = n%10;
            n = n/10;
            sum = sum + p;
            i++;
        }
        return sum ;
    }
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sum(n);
        System.out.print(b);
    }
}