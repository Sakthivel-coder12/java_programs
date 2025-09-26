public class lps 
{
    public static void main(String[] args) 
    {
        String str = "abac";
        int n = str.length();
        int dp[][] = new int[n][n];
        for(int i = 0;i<n;i++)
        {
            dp[i][i] =1;
        }
        for(int i = 2;i<=n;i++)
        {
            for(int j = 0;j<n-i;j++)
            {
                int k = i + j -1;
                if(str.charAt(j) == str.charAt(k))
                {
                    dp[j][k] =  (i == 2) ? 2  : dp[j+1][k-1] +2;
                }
                else
                {
                    dp[i][j] = Math.max(dp[j+1][k],dp[j][k-1]);
                }
            }
        }
        System.out.println(dp[0][n-1]);
    }    
}
