import java.util.Scanner;
class Factor1{
    public int f1(int [] arr , int n){
        int p = 0;
        while(p<n){
            if(n % (p + 1) == 0){
                arr [p] = (p + 1);
            }
            else{
                arr[p] = 0;
            }
            ++p;
        }
        return p ;
    }
}
class Factor2{
    public void f2(int n){
        int [] arr = new int [n];
        Factor1 f = new Factor1();
        int p = f.f1(arr , n);
        boolean b = true;
        int i = 0;
        while(i < p ){
            if(arr[i] == 2 || arr[i] == 1|| arr[i] == 0){
                if(arr[i] == 2){
                    System.out.print(arr[i]+"\t");
                }
            }
            else{
                for(int j = 2; j < arr [i]; j++){
                    if(arr [i] % j == 0)
                    {
                        b = false;
                    }
                }
                if(b){
                    System.out.print(arr [i]+"\t");
                    b = true;
                } 
            }
            i++;
        }
    }
}
class Question10{
    public static void main (String[] arg)
    {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        Factor2 t = new Factor2();
        t.f2(n);
    }
}
