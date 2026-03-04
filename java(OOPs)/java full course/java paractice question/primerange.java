import java.util.Scanner;

class Question2
{
    static void range(int a , int b)
    {
        boolean t = true;
        if(a==2 || a==1)
        {
            System.out.print("the prime numbers in between "+a+" and "+b+" is= 2");
            int i = 3;
            while(i<=b)
            {
                int j;
                for(j=2;j<i;j++)
                {
                    if(i % j == 0)
                    {
                        t = false;
                    }
                }
                if(t)
                {
                    System.out.print(" "+i);
                }
                i++;
                t = true;
            }
        }
        else if(a!=2)
        {
            System.out.print("the prime numbers in between "+a+" and "+b+" is= ");
             while(a<=b)
            {
                int j = 2;
                while(j<a)
                {
                    if(a % j == 0)
                    {
                        t = false;
                    }
                    j++;
                }
                if(t)
                {
                    System.out.print(" "+a);
                }
                a++;
                t = true;
            }
        }
    } 
    public static void main (String [] arr)
    {
        Scanner sc = new Scanner(System.in);
        int a , b;
        a = sc.nextInt();
        b = sc.nextInt();
        range(a,b);
    }
}