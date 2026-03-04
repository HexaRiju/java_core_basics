import java.util.Scanner;
import java.math.*;
class Binary{
    static void ans(int n){
        int c;
        double sum;
        sum = 0.0;
        c = 0;
        while(n>0){
            sum = sum + (n%10)*Math.pow(2,c++);
            n = n/10;
        }
        System.out.print("the number is = "+sum+" after converting binary to decimal");
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ans(n);
    }
}