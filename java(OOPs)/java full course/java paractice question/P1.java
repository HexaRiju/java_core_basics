import java.util.*;

public class P1 {

    public static int firstMissingPositive(int[] num) {
        int j, k;
        j = k = 0;
        int[] a1 = new int[num.length];
        int[] a2 = new int[num.length];
        for (int i = 0; i < num.length; i++) {

            if (num[i] >= 0) {
                a1[j] = num[i];
                j++;
            } else if (num[i] < 0) {
                a2[k] = num[i];
                k++;
            }
        }
        System.err.println(j);
        if (j == 0) {
            return 1;
        } else {
            Arrays.sort(a1);
            System.out.println(a1[0]);
            for (int i = 0; i < j - 1; i++) {
                if (a1[0] > 1) {
                    return 1;
                } else if (a1[i] + 1 != a1[i + 1] && j > 1) {
                    return a1[i] + 1;
                }
            }
        }
        if (a1[0] > 1) {
            return 1;
        }
        return a1[j - 1] + 1;
    }

    public static void main(String[] arg) {
        int n = 0;
        Scanner s = new Scanner(System.in);
        n = s.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        int i = firstMissingPositive(arr);
        System.out.println(i);
    }
}