import java.util.*;

public class Power {
    public static boolean calculation(int n) {
        int i = 0;
        long x = 1;
        Boolean B = false;
        if (n == 1) {
            B = true;
        } else {
            while (true) {
                x = x * 2;
                if (n == x) {
                    B = true;
                    break;
                } else if (x > n) {
                    break;
                }
            }
        }
        return B;
    }

    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Boolean b = calculation(n);
        System.out.println(b);
    }
}
