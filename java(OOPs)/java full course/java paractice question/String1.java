import java.util.Scanner;
public class String1 {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        int i = 0;
        for(char c : a.toCharArray()){// using a. toCharArray we convert the string to char array
            i++;
        }
        System.out.println(i);
    }
    
}