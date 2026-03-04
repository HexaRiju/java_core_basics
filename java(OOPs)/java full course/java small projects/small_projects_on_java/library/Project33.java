package small_projects_on_java.library;
import java.util.Scanner;
import java.util.Random;
class Library
{
    public void bookAvailable(int [] c,int a)
    {
        System.out.println("the available books are ");
        for(int i=0;i<a;i++)
        {
            System.out.println("Book "+c[i]);
        }
    }
    public void bookIssued(int [] b,int k)
    {
        System.out.println("the books you take are-");
        for(int i=0;i<k;i++)
        {
            System.out.println("Book "+b[i]);
        }
    }
    public void returnBook(int k)
    {
        if(k<4 && k>1)
        {   
            System.out.println("return books in 10 days");
        }
        if(k==1)
        {
            System.out.println("return after 1 day");
        }
        if(k>=4 && k<=5)
        {
            System.out.println("return after 20 days");
        }
    }
}
class Project33
{
    public static void main(String[] arr)
    {   Library p = new Library();
        int [] c = new int [30];
        int [] b = new int [5];
        int k;
        Random r = new Random();
        int a = r.nextInt(30)+1;
        for(int i=0 ;i<a;i++)
        {
            int h = r.nextInt(30)+1;
            c[i] = h;
        }
        p.bookAvailable(c,a);
        Scanner sc = new Scanner(System.in);
        System.out.println("no. of books you wants (maximum 5)=");
        k = sc.nextInt();
        int w = k;
        for(int i=0;i<k;i++)
        {
            Scanner s = new Scanner(System.in);
            System.out.println("the books you want = ");
            int g = s.nextInt();
            for(int j=0;j<a;j++)
            {
                if(g==c[j])
                {
                    b[i]=g;
                }
            }
        }
        p.bookIssued(b,k);
        p.returnBook(k);
    }     
}