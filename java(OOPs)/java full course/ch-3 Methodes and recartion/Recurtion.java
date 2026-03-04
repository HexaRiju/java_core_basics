import java.util.Scanner;
class Recurtion{
    static int fac(int n ){
        if(n == 1){
            return 1;
        }
        else{

            return n * fac(n-1);// factorial concept with recurtion.
        }              
    }
    public static void main(String [] arr){
        int a = 0;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        System.out.print(fac(a));
    }
}