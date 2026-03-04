import java.util.*;
public class String4 {
    static String ans(String a){
        int n1 = 'A';
        int n2 = 'z';
        String S = "";
        for(int i = 0 ; i < a.length() ; i++ ){
            int p = a.charAt(i);
            if(p >= n1 && p <= n2){
                S = S + a.charAt(i);
            }
        }
        return S;
    }
    public static void main(String[] arr){
        Scanner sc  = new Scanner(System.in);
        String a = sc.nextLine();
        System.out.println(ans(a));
    }
}
