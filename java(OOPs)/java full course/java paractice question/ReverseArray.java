class Reverse{
    public static void main(String[] arg){
        int []arr  = {1,2,3,4,5,6,7,8,9};
        int []b = new int[arr.length];
        for(int i = 0 ; i < arr.length ; i++){
            b[i] = arr[arr.length-1-i];
        }
        for(int j = 0 ; j < arr.length ; j++){
            arr[j] = b[j];
        }
        for(int k = 0 ; k < arr.length ; k++){
            System.out.println(arr[k]);
        }
    }
}