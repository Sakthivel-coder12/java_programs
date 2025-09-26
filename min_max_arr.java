import java.util.*;
public class min_max_arr 
{
    public static void main(String args[])
    {
        Scanner ni = new Scanner(System.in);
        System.out.print("Ente the number of elements:");
        int n = ni.nextInt();
        int arr[] = new int[n];
        int min = 0, max = 0;
        for(int i = 0 ; i<n; i++)
        {
            arr[i] = ni.nextInt();
        }

        for(int i = 0 ; i < n; i++)
        {
            if(max == 0 || arr[i]>max)
            {
                max = arr[i];
            }
            else if (min == 0 || arr[i] < min)
            {
                min = arr[i];
            }

        }
        System.out.println("The maximum element in the array: " + max);
        System.out.println("The minimum element in the array: " + min);

    }    
}
