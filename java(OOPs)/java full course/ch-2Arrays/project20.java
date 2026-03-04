class Project20
{
    public static void main(String arr[])
    {
        int [] n= {1,5,8,90,144,0,78,55};
        int max = n[0];
        int min =n[0];
        for(int i=1;i<n.length;i++)
        {
            if(max<n[i])
            {
                max=n[i];
            }
            if(min>n[i])
            {
                min=n[i];
            }
        }
        System.out.println("the maximum value= "+max+" the minimum value= "+min);
    }
}