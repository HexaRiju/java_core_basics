import java.math.*;
import java.util.Scanner;
class Power{
    public static void main ( String[] arr){
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int power = sc.nextInt();
        System.out.print(Math.pow(base , power));
    }
}