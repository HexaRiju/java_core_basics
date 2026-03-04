import java.util.Scanner;
class Fib{
    static void fib(int n){
        int f,f1,f2,i;
        f1 = 0;f2 = 1;i = 1;
        System.out.print("\t"+f1+"\t"+f2);
        while(i <= n-2){
            f =f1 + f2;
            f1 = f2;
            f2 = f;
            System.out.print("\t"+f);
            i++;
        }
    
    }
    public static void main (String [] arr){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fib(n);
    }
}