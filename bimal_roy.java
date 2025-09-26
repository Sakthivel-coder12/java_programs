import java.util.*;
public class bimal_roy
{
    
    public static void main(String args[])
    {
        Scanner ni = new Scanner(System.in);
        ArrayList<String> shop = new ArrayList<String>();
        System.out.print(" 1. Enter the number of the items purchased by BIMAL ROY:");
        int n = ni.nextInt();
        ni.nextLine();
        for(int i = 0;i<n;i++)
        {
            shop.add(ni.nextLine());
        }
        System.out.println(" \n2. Display the array elements using for loop : ");
        for(int i = 0;i < n ;i++)
        {
            System.out.println(shop.get(i));
        }
        System.out.println("\n3.Display the second and fourth element :");
        System.out.println("Second element :  " + shop.get(1) +"\n" + "fourth element :  " + shop.get(3) );
        
        System.out.println("\n4.Modify the item name PEN as Tooth Brush");
        for(int i = 0;i<n;i++)
        {
            if(shop.get(i).equalsIgnoreCase("PEN"))
            {
                shop.set(i,"Tooth_Brush");
            }
        }
        System.out.println("\nThe products after modification is :" + shop);
        

        System.out.println("\n5.Display the elements using iterator :");
        Iterator<String> itr = shop.iterator();
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }

        Collections.sort(shop);
        System.out.println("\n6.The sorted ArrayList is :" + shop);


        System.out.print("\n\n7.Enter the element that you want to search: ");
        String str1 = ni.nextLine();
        if(shop.contains(str1))
        {
            System.out.println("The item  " + str1 + " is found :");
        }
        else
        {
            System.out.println("The item  " + str1 + "  not is found :");
        }
    }
}