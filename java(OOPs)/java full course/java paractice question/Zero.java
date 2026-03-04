import java.util.Scanner;
class Zero{
    static int number(int n){
        int val = 0;
        int p = 0;
        int sum = 0;
        while(n > 0){
            p = n % 10;
            n = n / 10;
            val = val*10 + ans(p);
        }
        while(val > 0){
            sum = (sum*10) + (val%10);
            val = val / 10;
        }
        return sum;

    }
    static int ans(int p){
        switch(p){
            case 0: return 1;
            case 1: return 1;
            case 2: return 2;
            case 3: return 3;
            case 4: return 4;
            case 5: return 5;
            case 6: return 6;
            case 7: return 7;
            case 8: return 8;
            case 9: return 9;
            default: return 0;     
        }
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(number(n));
    }
}