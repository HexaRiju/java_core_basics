import java.util.Scanner;
class ChakePrimenumber
{
    public boolean prime_number(int n)
    {
        boolean a = true;
        int i = 2;
        if( n == 2)
        {
            System.out.println("this is a prime number");
        }
        else
        {   
            while(i<n)
            {
                if(n % i == 0)
                {
                    a = false;
                }
                i++;
            }
            if(a)
            {
                System.out.println("this is a prime number ");
            }
            else
            {
                System.out.println("this is not a prime number");
            }
        }
        return a;
    }
}
class Question1
{
    public static void main(String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number= ");
        int n = sc.nextInt();
        ChakePrimenumber p = new ChakePrimenumber();
        boolean b = p.prime_number(n);
    }
}