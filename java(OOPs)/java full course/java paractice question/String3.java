import java.util.*;
public class String3 {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String c = "";
        for(int i = a.length()-1 ; i >= 0 ; i--){
            c = c+a.charAt(i);
        }
        System.out.println(c);
        if(a.equals(c)){
            System.out.printf("the String %s is palindrom",a);
        }
        else{
            System.out.printf("not a palindrom");
        }
    }
}
