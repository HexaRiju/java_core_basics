import java.util.Scanner;
class Question5
{
    static boolean rev(int n)
    {
        int p,rev = 0;
        int k = n;
        int i = 0;
        boolean t = false;
        while(n > 0)
        {
            p = n%10;
            n = n/10;
            rev = rev*10 + p;
            i++;
        }
        t = (k == rev);
        return t;
    }
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(rev(n))
        {
            System.out.print(n+" is a palindrom number");
        }
        else 
        {
            System.out.print(n+" is not a palindrom number");
        }
    }
}