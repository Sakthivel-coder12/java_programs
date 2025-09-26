import java.util.Scanner;
interface operation
{
    double performoperation(double a,double b,double c,double d); 
}
interface addition extends operation
{
    double add(double a,double b);
}
interface subtract extends operation
{
    double sub(double a,double b);
}
interface multiply extends operation
{
    double mult(double a,double b);
}
interface division extends operation
{
    double div(double a,double b);
}
class complexcal implements operation,addition,subtract,multiply,division
{
    
    public double add(double a,double b)
    {
        return a+b;
    }
    public double sub(double a,double b)
    {
        return a-b;
    }
    public double mult(double a,double b)
    {
        return a*b;
    }
    public double div(double a,double b)
    {
        return a/b;
    }
    public double performoperation(double a,double b,double c,double d)
    {
        return div(mult(add(a,b) ,sub(c,d)) , d);
    }
}
public class calsinter 
{
    public static void main(String args[])
    {
        double a,b,c,d;
        Scanner ni = new Scanner(System.in);
        System.out.println("Enter the values of a,b,c,d");
        a = ni.nextDouble();
        b = ni.nextDouble();
        c = ni.nextDouble();
        d = ni.nextDouble();
        complexcal o = new complexcal();
        double ans = o.performoperation(a,b,c,d);
        System.out.println("The  composite number is :" + ans);
    }   
}
