class Project19
{
    public static void main(String arr[])
    {
        int [] hoho = {1,2,3,4,5,6,7,8,9};
        int t=0;
        for(int i=0;i<4;i++)
        {
            t=hoho [8-i];
            hoho[8-i]=hoho[i];
            hoho[i]=t;
        }
        for(int j=0;j<9;j++)
        {
            System.out.printf("%d",hoho[j]);
        }

    }
}