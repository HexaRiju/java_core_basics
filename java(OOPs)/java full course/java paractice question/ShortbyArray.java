import java.util.Scanner;
class Short2{
    static void ans (int []a){
        int []b = {20,1,18,39};
        int []c = new int [a.length];
        int k = 0;
        for(int i = 0 ; i < b.length ; i++){
            for(int j = 0 ; j < a.length ; j++){
                if(b[i] == a[j]){
                    c[k] = a[j];
                    k++;
                }
            }
        }
        int g = k;
         for(int i = 0 ; i < a.length ; i++){
            if(a[i] != b[0] && a[i] != b[1] && a[i] != b[2] && a[i] != b[3]){
                c[k] = a[i];
                k++;
            }
        }
        for(int i = g ; i < c.length ; i++){
            for(int j = g ; j < c.length -1 ; j++){
                if(c[j] > c[j+1]){
                    g = c[j+1];
                    c[j+1] = c[j];
                    c[j+1] = g;
                }
            }
        }
        for(int i = 0 ; i < c.length ; i++){
            System.out.print(c[i]+" ");
        }
    }
    public static void main(String[]arr){
        Scanner s = new Scanner(System.in);
        int []a = new int [11];
        for(int i = 0 ; i < a.length ; i++){
            a[i] = s.nextInt();
        }
        ans(a);
    }
}