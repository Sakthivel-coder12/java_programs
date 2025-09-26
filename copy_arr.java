import java.util.*;
public class copy_arr 
{
    public static void main(String args[])
    {
        Scanner ni = new Scanner(System.in);
        System.out.print("Ente the number of elements:");
        int n = ni.nextInt();
        int arr[] = new int[n];
        int copy[] = new int[n];
        for(int i = 0 ; i<n; i++)
        {
            arr[i] = ni.nextInt();
        }
        for(int i = 0 ; i<n; i++)
        {
            copy[i] = arr[i];
        }
        for(int i = 0 ; i<n; i++)
        {
            System.out.println(copy[i]);
        }
    }
}