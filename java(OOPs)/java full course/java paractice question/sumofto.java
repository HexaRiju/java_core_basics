import convert.chake.MyPublicChakenumber;
import java.util.Scanner;
class Mango{
    public static void main (String[] arg){
        Scanner s = new Scanner(System.in);
        MyPublicChakenumber c = new MyPublicChakenumber();
        int n = s.nextInt();
        int i = 2;
        boolean b = true;
        if(n == 4){
            System.out.print("4 = 2 + 2");
        }
        else if(n <= 3){
            System.out.print("not possible");
        }
        else{
               while(i <= n/2){
            b = true;
            if(i == 2){
                b = c.change((n - 2));
                if(b){
                    System.out.println(n+"="+"2"+(n-2));
                }
            }
            else{
                b = c.change(i);
                if(b){
                    b = c.change((n -i));
                    if(b){
                        System.out.println(n+"="+i+"+"+(n - i));
                    }
                }
            }
            i++;
        }
        }
    }
}