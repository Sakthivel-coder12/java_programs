import java.util.*;
public class oops
{
    public static void main(String args[])
    {
        Stack<String> oops_books = new  Stack<String>();
        Scanner ni = new Scanner(System.in);
        System.out.print("1.Enter the number of oops book details that you are going to add :");
        int n = ni.nextInt();
        ni.nextLine();
        for(int i = 0;i < n;i++)
        {
            oops_books.push(ni.nextLine());
        }
        System.out.println(oops_bo
        oks);
        System.out.println("\n2.Enter no. of elements need to pop : "  );
        int num = ni.nextInt();
        if(num<n)
        {
            for(int i= 0;i<num;i++)
            {
                System.out.println("popped element "+(i+1) +": " + oops_books.pop());
            }
        }
        System.out.println("\n3.check whether the  stack is empty or not using empty() ");
        if(oops_books.empty())
        {
            System.out.println("The stack is empty  so there is not PEEK of the stack ");
        }
        else
        {
            System.out.println("The stack is  not empty ");
            System.out.println("\n\n4.The peek of the statc is : " + oops_books.peek());
        }
        System.err.println("\n5.iterate the elements and display :");
        for(int i = 0;i<n-num;i++)
        {
            System.out.println(oops_books.get(i));
        }       
    }
}