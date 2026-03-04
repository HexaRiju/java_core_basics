import java.util.Scanner;
class Perfectnumber{
    static boolean b = false;
    static boolean perfect(int n){
        int sum = 0;
        int i = 1;
        while(i < n){
            if(n % i == 0){
                sum = sum + i;
            }
            i++;
        }
        if(sum == n){
            b = true;
        }
        return b;
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        perfect(n);
        if(b){ 
            System.out.print(n+" is a perfect number");
        }
    }
}
        