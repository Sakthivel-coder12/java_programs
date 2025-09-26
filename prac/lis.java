public class lis 
{
    public static void main(String args[])
    {
        int arr[] = {1,11,2,10,4,5,2,1,3};
        int list[] = new int[arr.length];
        list[0] = 1;
        for(int i = 1;i<arr.length;i++)
        {
            list[i] = 1;
            for(int j = 0;j<i;j++)
            {

                if(arr[i] > arr[j] && list[i]<list[j] +1)
                {
                    list[i] = list[j] + 1;
                }
            }
        }
        int max = 0;
        for(int i = 0;i<list.length;i++)
        {
            if(max<list[i])
            {
                max = list[i];
            }
        }
        System.out.println(max);
    }    
}
