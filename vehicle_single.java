import java.util.*;
class vehicle
{
    Scanner ni = new Scanner(System.in);
    double base_eff,wei_fac,eng_fac,eng_type;
    void get()
    {
        System.out.print("Enter the base_efficiency of the vehicle:");
        base_eff = ni.nextDouble();
        System.out.print("Enter the weight factor of the vehicle:");
        wei_fac = ni.nextDouble();
        System.out.print("Enter the engine factor of the vehicle:");
        eng_fac = ni.nextDouble();
        System.out.print("Enter the engine type of the vehicle:");
        eng_type = ni.nextDouble();
    }
}
class car extends vehicle
{
    double efficiency;
    void cal_efficiency()
    {
        efficiency = base_eff - (wei_fac *wei_fac) + (eng_fac * eng_type);
        System.out.println("The fuel efficiency of the car engine is :" + efficiency);
    }
    
}


public class vehicle_single 
{
    public static void main(String args[])
    {
        car c = new car();
        c.get();
        c.cal_efficiency();
    }
    
}
