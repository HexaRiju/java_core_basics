import java.util.Scanner;// we can aslo find LCM from this

class Gcd {
    static void number(int num1, int num2) {
        int i = 1;
        int j = 1;
        int x = 0;
        while (i <= num1) {
            if (num1 % i == 0) {
                while (j <= num2) {
                    if (num2 % j == 0 && i == j) {
                        x = j;
                        break;
                    }
                    j++;
                }
                j = 1;
            }
            i++;
        }
        System.out.print("the GCD of " + num1 + " and " + num2 + " is " + x + " and the LCM is = " + (num1 * num2) / x);
    }

    public static void main(String[] arr) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        number(num1, num2);
    }
}
