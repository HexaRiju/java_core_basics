import java.util.Scanner;//make upper to lower case
class Project7
{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("your name-");
        String ch=sc.next();
        String n=ch.toLowerCase();
        System.out.println(n);
    }
}