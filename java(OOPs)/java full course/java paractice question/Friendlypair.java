import java.util.Scanner;
class Pair{
    static void pair(int num1 , int num2){
        int i , j;
        i = 1;j = 1;
        int sum = 0;
        int sum2 = sum;
        while(i < num1){
            if(num1 % i == 0){
                sum = sum + i;
            }
            i++;
        }
        while(j < num2){
            if(num2 % j == 0){
                sum2 = sum2 + j;
            }
            j++;
        }
        if((sum/num1) == (sum2/num2)){
            System.out.print(num1+"\t"+num2+" are friendly pair");
        }
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        pair(num1 , num2);
    }
}