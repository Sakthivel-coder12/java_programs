import java.util.*;
public class lcs 
{
    public static void main(String[] args) 
    {
        Scanner ni = new Scanner(System.in);
        String str1 = ni.next();
        String str2 = ni.next();
        int n = str1.length();
        int m = str2.length();
        int table[][] = new int[n+1][m+1];
        for(int i = n-1;i>=0;i--)
        {
            for(int j = m-1;j>=0;j--)
            {
                if(str1.charAt(i) == str2.charAt(j))
                {
                    table[i][j] = 1 + table[i+1][j+1];
                }
                else
                {
                    table[i][j] = Math.max(table[i][j+1],table[i+1][j]);
                }
            }
        }
        System.out.println(table[0][0]);
    }    
}
