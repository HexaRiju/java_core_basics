import java.util.Scanner;
class Sum{
    static boolean b = true ;
    static int i = 2;
    static boolean B = false;
    static void ans(int n){
        if( n == 4){
            System.out.print("the number  is 2");
        }
        else if(n <=3 ){
            System.out.print("not possible");
        }
        else{
            while(i <= n/2){
                b = true;
                if( i == 2){
                    for(int j = 2 ; j < (n-2) ; j++){
                        if((n-2)%j == 0){
                            b = false;
                        }
                    }
                    if(b){
                        System.out.println("the numbers are 2 , "+(n-2));
                    }
                }
                else{
                   for(int p = 2 ; p < i ; p++){
                    if(i % p == 0){
                        b = false;
                    }
                   }
                   if(b){
                    for(int k = 2 ; k < (n-i) ; k++ ){
                        if((n-i)%k == 0){
                            b = false;
                        }
                    }
                    if(b){
                        System.out.println("the numbers are "+i+","+(n-i));
                        B = true;
                    }
                   }
                }
                i++;
            }          
        }
        if(!B){
            System.out.print("not possible");
        }
    }
    public static void main (String[] arg){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ans(n);
    }
}
