class Array2 {
    public static void main(String[] arr) {
        int[] a = { 1, 2, 3, 2, 3, 4, 4, 5, 5, 5, 6, 2, 8, 9 };
        int c = 0;
        int[] t = new int[a.length + 2];
        int p = 0;
        t[0] = 0;
        boolean b = true;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if (a[i] == a[j]) {
                    c++;
                }
            }
            for (int k = 0; k <= p; k++) {
                if (a[i] == t[k]) {
                    b = false;
                    break;
                }
            }
            if (c > 1 && b) {
                System.out.println(a[i] + "comes" + c + "times");
                t[p] = a[i];
            }
            c = 0;
            b = true;
            p = p + 1;
        }
        for (int r = 0; r <= p; r++) {
            if (t[r] != 0) {
                System.out.print(t[r]);
            }
        }
    }
}
