import java.util.Scanner;
class Short{
    static void factor(int n){
        int i = 2;
        int j = 2;
        boolean b =true;
        while(i<=n){
            if(n % i == 0){
                if(i == 2){
                    System.out.print(i+"\t");
                }
                else{
                    while(j < i){
                        if(i % j == 0){
                            b =false;
                        }
                        j++;
                    }
                    if(b){
                        System.out.print(i+"\t");
                        b =true;
                    }
                }
            }
            i++;
        }
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        factor(n);
    }
}