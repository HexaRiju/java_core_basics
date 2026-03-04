import java.util.Scanner;
class Project16
{
    public static void main(String arr[])
    {
        int []a={99,0,100,40,5};
        int i=1;
        int m=0;
        boolean c= false;
        while(i>0)
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the int you want to search = ");
            int n=sc.nextInt();
            while(m<a.length)
            {
                if(n==a[m])
                {
                    System.out.print("it is present in the array");
                    c=true;
                }
                m++;
            }
            if(c)
            {
                break;
            }
            i++;
        }
    }
}