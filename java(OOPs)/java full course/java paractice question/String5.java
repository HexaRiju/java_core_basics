import java.util.*;
public class String5 {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = "";
        char [] c = a.toCharArray();
        int i = 0;
        while( i < c.length) {
            if(c[i] == ' '){
                c[i - 1] = Character.toUpperCase(c[i - 1]);
                c[i + 1] = Character.toUpperCase(c[i + 1]);
            }
            else if(i == 0 || i == a.length()-1){
                c[i] = Character.toUpperCase(c[i]);
            }
            i++;
        }
        i = 0;
        while( i < a.length()){
            b = b + c[i];
            i++;
        }
        System.out.println(b);
    }
}
