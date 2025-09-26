public class heapsort 
{
    public void sort(int arr[])
    {
        int n = arr.length;
        for(int i = n/2-1;i>=0;i--)
        {
            heapfy(arr,n,i);
        }
        for(int i  = n-1;i>0;i--)
        {
            int swap = arr[0];
            arr[0] = arr[i];
            arr[i] = swap;
            heapfy(arr, i, 0);
        }
    }
    public void heapfy(int arr[],int n,int i)
    {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if(left < n && arr[left] > arr[largest])
        {
            largest = left;
        }
        if(right < n && arr[right] > arr[largest])
        {
            largest = right;
        }
        if(largest != i)
        {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapfy(arr,n,largest);
        }
    }
    public static void main(String args[])
    {
        int arr[] = {20,-19,39,40};
        heapsort h = new heapsort();
        h.sort(arr);
        for(int i = 0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }    
}
