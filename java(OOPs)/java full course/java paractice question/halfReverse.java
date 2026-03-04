class Short{
    public static void main(String[]arr){
        int []a = {1,90,34,89,7,9};
        for(int i = 0 ; i < a.length ; i++){
            for(int j = 0 ; j < a.length-1 ; j++){
                int t = 0;
                if(a[j] > a[j+1]){
                    t = a[j+1];
                    a[j+1] = a[j];
                    a[j] = t;
                }
            }
        }
        for(int i = 0 ; i < a.length/2 ; i++){
            System.out.print(a[i]+" ");
        }   
       for(int j = a.length-1 ; j >= a.length/2 ; j--){
            System.out.print(a[j]+" ");
        }
    }  
}