import java.util.*;
import convert.DtoBinery;

public class CodeCretor {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] a = s.toCharArray();
        int i = 0;
        int[] p = new int[a.length];
        DtoBinery d = new DtoBinery();
        while (i < a.length) {
            p[i] = a[i];
            i++;
        }
        i = 0;
        while (i <= p.length) {
            System.out.print(d.number(p[i]) + " ");
            i++;
        }
    }
}
