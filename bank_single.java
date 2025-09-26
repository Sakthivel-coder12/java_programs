import java.util.*;
class   bankaccount
{
    Scanner ni = new Scanner(System.in);
    double amt=0.0;
    double with;
    void deposite()
    {
        System.out.print("Enter the amount that you want to deposite:");
        amt = ni.nextDouble();
    }
    void with_draw()
    {
        System.out.print("Enter the amount that you want to withdraw:");
        with = ni.nextDouble();;
        if(with <= amt)
        {
            amt -= with;
            System.out.println("The amount " + with + " was credited from your account:");
        }
        else
        {
            System.out.println("The amount " + with + " was exists the limit you have only " + amt + "in your account");

        }
    }
    void balance()
    {
        System.out.println("The balance in your account is :" + amt);
    }
}
class saving_act extends bankaccount
{
    void saving()
    {
        double A;
        System.out.println("Enter the rate of interest ,no.of years that you invest the money and time period that you can pay back:");
        double r = ni.nextDouble();
        double n = ni.nextDouble();
        double t = ni.nextDouble();    
        A = Math.pow(amt *(1 + r/n),n*t);
        System.out.println("The amount after some years in the saving account is :" + A);
    }
}

public class bank_single 
{
    public static void main(String args[])
    {
        saving_act n = new saving_act();
        n.deposite();
        n.with_draw();
        n.balance();
        n.saving();
    }
    
}
