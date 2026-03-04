class Array1{
    public static void main(String[] arg){
        int [] arr = {3,5,9,1,4,7};
        int t = 0;
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr.length - 1 ; j++){
                if(arr[j] > arr[j + 1]){
                    t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }
        System.out.println("the second smallest number is "+arr[1]);
    }
}