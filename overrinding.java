import java.util.*;th
class first
{
    void add()
    {
        System.out.println("First class");
    }
}
class second extends first
{
    void add()
    {
        System.out.println("Second class");
    }
}
public class overrinding 
{
    public static void main(String args[])
    {
        first ref;
        second o = new second();
        ref = o;
        ref.add();
    }
    
}
