        import java.util.*;
        interface price
        {
            final static int ice_price = 50;
            final static int veg_price = 30;
            final static int tea_price = 20;
            void birthday_party();
        }
        class cal implements price
        {
            public void birthday_party()
            {
                int sum = 0;
                Scanner ni = new Scanner(System.in);
                System.out.println("Enter the number of participant in the birthday : ");
                int n = ni.nextInt();
                ni.nextLine();
                for(int i=0;i<n;i++)
                {
                    int n_ice=0,n_veg=0,n_tea=0,tot = 0;
                    System.out.println("Enter the items that you want ice_cream,veg_buff and tea");
                    String items = ni.nextLine();
                    String arr[] = items.split("[, ]+");
                    for(String s : arr)
                    {
                        switch (s.toLowerCase())
                        {
                            case "veg_buff":
                                System.out.println("Enter number of veg_buff:");
                                n_veg = ni.nextInt();
                                ni.nextLine();
                                break;
                            case "ice_cream":
                                System.out.println("Enter number of ice_cream:");
                                n_ice = ni.nextInt();
                                ni.nextLine();
                                break;
                            case "tea":
                                System.out.println("Enter number of tea:");
                                n_tea = ni.nextInt();
                                ni.nextLine();
                                break;
                            default:
                                System.out.println("No such items is found:");
                        }    
                        
                    }
                    tot = ((ice_price*n_ice) + (veg_price*n_veg) + (tea_price * n_tea));
                    System.out.println("The person " + (i+1) + " Bill is " + tot);
                    sum += tot;
                }
                System.out.println("The sum of the total amout is :" + sum);
            }
        }
        public class birthday 
        {
            public static void main(String args[])
            {
                cal o = new cal();
                o.birthday_party();
            }
        }
