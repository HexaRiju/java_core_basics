import java.util.*;
public class String2 {
    public static void main(String[] arr){
        
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = "";
        for(int i = 0 ; i < a.length() ; i++){
            char c = a.charAt(i);
            if(Character.isUpperCase(c)){
                c = Character.toLowerCase(c);
                b = b + c;// here i use Chareter.isUpperCase(c) to chake if the char is upper case or not and to conver the upperr to lower case i use Charector.toLowercase(c)
            }
            else if(Character.isLowerCase(c)){
                c = Character.toUpperCase(c);
                b = b + c;
            }
        }
        System.out.println(b);
    }
}
