class Pokemon
{
    public static void main(String[] arg){
        int [][]a = {{10,20},{30,40},{50,60},{20,10},{40,30}};
        for(int i = 0; i < 5 ; i++){
            for(int j = i+1 ; j < 5 ; j++){
                if(a[i][0] == a[j][1] && a[i][1] == a[j][0]){
                    System.out.println("{"+a[i][0]+","+a[i][1]+"}");
                }
            }
        }
    }
}