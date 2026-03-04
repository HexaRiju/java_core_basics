class Subsate{
    static boolean Pikachu(int[]a,int[]b){
        int []c = {0,0,0};
        int p = 0;
        for(int i = 0 ; i < b.length ; i++){
           for(int j = 0 ; j < a.length ; j++){
            if(b[i] == a[j]){
                c[i] = a[j];
            }
           } 
        }
        boolean B = true;
        for(int i = 0 ; i < c.length ; i++){
            if(c[i] == 0){
                B = false;
            }
        }
        return B;
    }
    public static void main(String[] arr){
        int []a = {1,2,3,4,5,6,7,8,9};
        int []b = {2,5,15};
        if(Pikachu(a,b)){
            System.out.println("yes b is sub set of a");
        }
        else{
            System.out.println("not sub set");
        }

    }
}