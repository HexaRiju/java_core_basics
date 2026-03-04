import java.util.Scanner;
class permutation{
    static int calculation(int n){
        if(n == 1){
            return 1;
        }
        else{
            return n * calculation(n - 1);
        }
    }
    static int calculation2(int i){
        if(i == 1){
            return 1;
        }
        else{
            return i * calculation2(i - 1);
        }
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of sets");
        int n = sc.nextInt();
        System.out.println("enter the number of people");
        int r = sc.nextInt();
        if(n >= r){
            System.out.println("the number of permutation is "+calculation(n) / calculation2(n - r));
        }
        else{
            System.out.println("not valide");
        }
    }
}