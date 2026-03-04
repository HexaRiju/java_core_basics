import java.util.Scanner;//if there is the string not present it give index -1 ,thats why i use a>0or b>0 fot true ,fulse.
class Project10
{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter some thing--");
        String ch=sc.nextLine();
        int a=ch.indexOf("   ");
        int b=ch.indexOf("  ");
        boolean c=a>0;
        boolean d=b>0;
        System.out.println("there is a tripal space "+c+" ,there is a double space "+d);
    }
}