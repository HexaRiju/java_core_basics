package convert;
import java.util.Scanner;
import java.math.*;
public class DtoBinery {
    public static int number(int n){
        int val = 0;
        int sum = 0;
        int i , c;
        i = 0; c =0;
        //if(n == 2){
            //return 10;
        
        //else{
            while(n > 0){
                sum = sum*10 + n%2;
                n = n/2;
                i++;
            }
            while( c <= i){
                val = val*10 + sum%10;
                sum = sum /10;
                c++;
            }
            return val;
        
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(number(n));
    }
}

