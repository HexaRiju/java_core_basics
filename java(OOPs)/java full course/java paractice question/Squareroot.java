import java.util.Scanner;
import java.math.*;
class Square{
    public static void main (String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(Math.floor(Math.sqrt(n)) == Math.ceil(Math.sqrt(n))){
            System.out.print(n+" is a perfect Square");
        }
    }
}