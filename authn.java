import java.util.*;
interface userauthentication
{
    void login(String str);
    void logout();
}
interface basicauthentication extends userauthentication
{
    void userpass();
}
interface twofactorauth extends userauthentication
{
    String sendvercode();
    String verifycode(String ssi,String pho);
}
class authsystem implements userauthentication,basicauthentication,twofactorauth
{
    Scanner ni = new Scanner(System.in);
    public void login(String ss)
    {
        if((ss.toLowerCase()).equals("yes"))
        {   
            System.out.println("You can now login:");
            userpass();
        }
    }
    public String sendvercode()
    {
        return "7904601132";
    }
    public String verifycode(String ssi,String ph)
    {
        if(ssi.equals(ph))
            return "code_match";
        return "no_match";
    }
    public void userpass()
    {
        System.out.println("Enter your username and the passkey and the phone number:");
        String user = ni.next();
        String pass = ni.next();
        String pho  = ni.next();
        String ver = sendvercode();
        String ve = verifycode(ver,pho);
        if(ve.equals("code_match"))
        {
            System.out.println("Your Sucessfully logined:");
        }
        else
        {
            System.out.println("verification code is fail.please try again:");
        }
    }
    public void logout()
    {
        System.out.println("You are logged out");
    }
}
public class authn
{
    public static void main(String args[])
    {
        Scanner no = new Scanner(System.in);
        System.out.println("Do you want to login:");
        String su = no.next();
        authsystem o = new authsystem();
        if(su.equalsIgnoreCase("yes"))
        {
            o.login(su);
        }
        else
        {
            o.logout();
        }
    }
}

