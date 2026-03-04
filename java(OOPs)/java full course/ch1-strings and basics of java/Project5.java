import java.util.Scanner;
class Project5
{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the KM value=");
        double K=sc.nextDouble();
        //conversion to KM to Miles.
        double Miles=K/1.609344;
         System.out.print(" soo "+K+" kilomiter is equal to "+Miles+" miles ");
        

    }
}