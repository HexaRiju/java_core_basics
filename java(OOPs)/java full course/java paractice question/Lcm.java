import java.util.Scanner;
class Lcm{
    static void number(int num1 , int num2){
        int i = 1;
        int j = 0;
        int x = 1;
        while(true){
            ++i;
           if(num1 % i == 0 && num2 % i == 0){
                num1 = num1/i;
                num2 = num2/i;
                j = i;
                i = 1;
                x = x*j;
            }
           else if(num1 % i == 0){
                num1 = num1/i;
                j = i;
                i = 1;
                x = x*j;
            }
            else if(num2 % i == 0){
                num2 = num2/i;
                j = i;
                i = 1;
                x = x*j;
            }
            else if(num1 == 1 && num2 == 1){
                break;
            }
        }
        System.out.print("the Lcm is == "+x);
    }
    public static void main(String[] arr){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        number(num1 , num2);
    }
}