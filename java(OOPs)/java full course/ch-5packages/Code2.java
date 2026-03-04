import java.util.Scanner;
class Out_put
{
    public void out ()
    {
        Scanner sc = new Scanner(System.in);
        String ch = sc.nextLine();
        System.out.println(ch);
    } 
}
class Code2
{
    public static void main (String[] arr)
    {
        Out_put a = new Out_put();
        a.out ();
    }
}