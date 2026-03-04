package small_projects_on_java.gess_number_game;
//guess the number game.
import java.util.Random;
import java.util.Scanner;
class Guess_number
{
    int n;
    boolean c;
    int a;
    public void hello()
    {
        Random r = new Random();
        a =r.nextInt(100)+1;
    }
    public boolean hoho()
    {
        c =(a==n);
        if(a>n)
        {
            System.out.println("the number is less than the number chosen by the computer");
        }
        else if(a<n)
        {
            System.out.println("the number is greater than the number chosen by the computer");
        }
        else
        {
            System.out.println("you chose the right number");
        }
        return c;
    }
}
class Project29
{
    public static void main(String[] arr)
    {    
        Guess_number k = new Guess_number();
        k.hello();
        int p=0;
        int u=0;
        while(true)
        {
            Scanner sc = new Scanner(System.in);
            k.n=sc.nextInt();
            boolean b=k.hoho();
            u=p++;
            if(b)
            {
                break;
            }
        }
       System.out.println("your attempt is " +(u+1));
    }
}