import java.util.Scanner;
class Decode{
    static void calculate(String a){
        int c = 0;
        for(int i = 0 ; i < (a.length()-1) ; i++ ){
            int p = Integer.parseInt(String.valueOf(a.charAt(i)))*10;
            int q = Integer.parseInt(String.valueOf(a.charAt(i+1)));
            int b = p + q ;
            if(b <= 26){
                c++;
            }
        }
        int n = c;
        int s = 1+((n*(n+1))/2);
        System.out.print("the tolel number of decode is "+c);
    }
    public static void main(String[] arr){
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        calculate(a);
    }
}