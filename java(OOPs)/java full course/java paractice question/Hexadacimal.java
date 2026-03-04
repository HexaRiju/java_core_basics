import java.util.Scanner;
import java.math.*;
class Hexadacimal{
    static double ans(String c){
        String s = "0123456789ABCDEF";
        int i = c.length();
        int p = 0;
        double val = 0;
        int k = i;
        while(p < i){
            char q = c.charAt(p);
            int u = s.indexOf(q);
            val = val + (Math.pow(16,--k)*u);
            p++;
        }
        return val;
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        String c = sc.nextLine();
        System.out.print(ans(c));
    }
}