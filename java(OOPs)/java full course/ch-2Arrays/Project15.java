import java.util.Scanner;
class Project15
{
    public static void main(String arr[])
    {
        int []sum=new int[5];
        int x=0;
        for(int i=0;i<5;i++)
        {
            Scanner sc=new Scanner(System.in);
            System.out.printf("the value of sum[%d]=",i);
            sum[i]=sc.nextInt();
            x=x+sum[i];
        }
        System.out.println("the sum is= "+x);
    }
}