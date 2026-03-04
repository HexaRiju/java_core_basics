package convert.chake;
import java.util.Scanner;
public class MyPublicChakenumber{
    public static boolean change (int n){
        boolean a = true;  
        for(int j = 2 ; j < n ; j++){
                if(n%j == 0){
                    a = false;
                }
        }
        return a;
    }
    public static void main(String[] arg){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        boolean b = change(n);
    }
}
