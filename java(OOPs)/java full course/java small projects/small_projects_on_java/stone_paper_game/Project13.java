package small_projects_on_java.stone_paper_game;
import java.util.Scanner;
import java.util.Random;
class Project13//rock paper seasor game. i use a code to generatre random number in a particular range.
// the main code is {Random r=new Random();
//                  int a=r.nextInt(max-min+1)+min;}
{
    public static void main(String arr[])
    {
        for(int i=1;i<=3;i++)
        {
            Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //1=rock;
        //2=paper;
        //3=seasor;
            //for computer who generate the random number in b/t 1 to 3;
        Random rn=new Random();
        int num=rn.nextInt(3)+1;
        System.out.println(num);
            if(num==1)
            {
                if(n==1)
                {
                    System.out.println("Draw");
                }
                else if(n==2)
                {
                    System.out.println("you win");
                }
                else
                {
                    System.out.println("you loose");
                }
            }
            else if(num==2)
            {
                if(n==2)
                {
                    System.out.println("Draw");
                }
                else if(n==1)
                {
                    System.out.println("loose");
                }
                else
                {
                    System.out.println("win");
                }
                
            }
            else if(num==3)
            {
                if(n==3)
                {
                    System.out.println("Draw");
                }
                else if(n==1)
                {
                    System.out.println("you win");
                }
                else
                {
                    System.out.println("you loose");
                }
            }
        }
    }
}