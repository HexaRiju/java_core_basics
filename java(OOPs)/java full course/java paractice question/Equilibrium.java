class Equilibrium{
    static int ans(int []a){
        int sum1 = 0;
        int sum2 = 0;
        int p = 0;
        for(int i = 1 ; i <= a.length -2 ; i++){
            sum1 = 0;
            for(int j = 0 ; j < i ; j++){
                sum1 = sum1+a[j];
            }
            sum2 = 0;
            for(int k = i+1 ; k < a.length ; k++ ){
                sum2 = sum2+a[k];
            }
            if(sum1 == sum2){
                p = a[i];
                break;
            }
            else{
                p = -1; 
            }
        }
        return p ;
    }
    public static void main(String[] arg){
        int []a = {1,2,3,4,5,1,2,3,4};
        System.out.println(ans(a));
    }
}