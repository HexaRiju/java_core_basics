import java.util.Scanner;
class Recurtion{
    static int c = 0;
    static int b = 1;
    static int a = 0;
    static void fib (int n){
       if(n > 0){
        c = a + b ;
        a = b;
        b = c;
        System.out.print("\t"+c);
        fib(n-2);
       }
    }
    public static void main (String [] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("\t"+a+"\t"+b);
        fib(n -1);
    }
}