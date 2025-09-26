public class lbs 
{
    public static void main(String args[])
    {
        int arr[] = {1,11,2,10,4,5,2,1,3};
        int list[] = new int[arr.length];
        int ids[] = new int[arr.length];

        list[0] = 1;
        for(int i = 1;i<arr.length;i++)
        {
            list[i] = 1;
            for(int j = 0;j<i;j++)
            {       
                if(arr[i] > arr[j] && list[i] < list[j] + 1)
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

        int n = arr.length;
        for(int i = 0;i<n;i++)
        {
            ids[i] = 1;
        }
        for(int i = n-2;i>=0;i--)
        {
            for(int j = n-1;j>i;j--)
            {
                if(arr[i] > arr[j] && ids[i] < ids[j] + 1)
                {
                    ids[i] = ids[j] + 1;
                }
            }
        }
        int mm = ids[0] + list[0] - 1;
        for(int i = 0;i<n;i++)
        {
            if(mm < ids[i]+list[i]-1)
            {
                mm = ids[i] + list[i] -1;
            }
        }
        System.out.println(mm);
    }    
}
