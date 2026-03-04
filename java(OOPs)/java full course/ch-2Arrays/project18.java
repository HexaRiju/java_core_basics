import java.util.Scanner;
class Project18
{
    public static void main(String arr[])
    {
       int [][] first=new int[2][3];
       int [][] second=new int[2][3];
       int [][] third=new int[2][3];
       for(int i=0;i<2;i++)
       {
        for(int j=0;j<3;j++)
        {
            Scanner sc=new Scanner(System.in);
            System.out.printf("enter the value first[%d][%d]",i,j);
            first [i][j] =sc.nextInt();
        }
       }
       for(int i=0;i<2;i++)
       {
        for(int j=0;j<3;j++)
        {
            Scanner sc=new Scanner(System.in);
            System.out.printf("enter the value second[%d][%d]",i,j);
            second [i][j] =sc.nextInt();
        }
       }
       for(int i=0;i<2;i++)
       {
        for(int j=0;j<3;j++)
        {
           third [i][j] =second [i][j]+first [i][j];
           System.out.printf("%2d",third[i][j]);
        }
        System.out.print("\n");
       }   
    }
}