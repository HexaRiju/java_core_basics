import java.util.Scanner;
class Querdinate
{
    public static void main(String [] arr){
        Scanner sc = new Scanner(System.in);
        int x , y;
        x = sc.nextInt();
        y = sc.nextInt();
        if(x > 0 && y > 0){
            System.out.println("in first Querdinate");
        }
        else if(x > 0 && y < 0){
            System.out.println("forth Querdinate");
        }
        else if(x < 0 && y > 0){
            System.out.println("second querdinate");
        }
        else if (x < 0 && y < 0){
            System.out.println(" thired querdinate");
        }
    }
}