import java.util.Scanner;
class value{
    static int number(int c){
        if(c == 0){
            return 1;
        }
        else{
            return c * number(c - 1);
        }
    }
    public static void main (String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = n;
        int sum = 0;
        while(n > 0){
            sum = sum + number(n%10);
            n = n/10;
        }
        if(sum == k){
            System.out.print(k+" it is a strong number ");
        }
        else{
            System.out.print("not a strong number");
        }
    }
}