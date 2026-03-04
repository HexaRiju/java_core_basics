import java.util.Scanner;
import java.math.*;
class Automorphic{
    static void automorphic(int n){
        double k = Math.pow(n , 2);
        if(n == (k%10)){
            System.out.print(n+" is a automorphic number");
        }
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        automorphic(n);
    }
}