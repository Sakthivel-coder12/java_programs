class overload
{
    int x,y,sum;
    void add(int a)
    {
        x = a;
        y = a;
        sum = a+a;
        System.out.println("sum is " + sum);
    }
    void add(int a1,int a2)
    {
        x = a1;
        y = a2;
        sum = x+y;
        System.out.println("Sum = " + sum );
    }
}
public class overloading 
{
    public static void main(String args[])
    {
        overload b = new overload();
        b.add(10);
        b.add(20,30);
    }    
}
