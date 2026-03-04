import java.util.Scanner;//replace space with under score.
class Project8
{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter-");
        String ch=sc.nextLine();
        String n=ch.replace(' ','_');
        System.out.println(n);
    }
}