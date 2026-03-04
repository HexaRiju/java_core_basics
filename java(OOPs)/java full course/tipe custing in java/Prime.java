import java.util.*;

public class Prime {
    public static int primeCount(int n) {
        int i = 2, count = 0;
        Boolean B = true;
        while (i < n) {
            B = true;
            int j = 2;
            while (j <= Math.sqrt(i)) { // Corrected this line
                if (i % j == 0) {
                    B = false;
                    break;
                }
                j++;
            }
            if (B) {
                count++;
            }
            i++;
        }
        return count;
    }

    public static void main(String[] arg) {
        int n = 0;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        System.out.println(primeCount(n));
        sc.close(); // Good practice to close the scanner
    }
}
