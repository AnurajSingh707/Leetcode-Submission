class Solution {
    public static int help(String s, int i, int j, int dp[][]){
    if( i == j){
        return 1;
    }
    if(i > j){
        return 0;
    }
    if(dp[i][j] != -1){
        return dp[i][j];
    }

    if(s.charAt(i) == s.charAt(j)){
        dp[i][j] = 2 + help(s, i+1, j-1, dp);
    } else {
        dp[i][j] =  Math.max(help(s, i+1,j, dp),help(s,i,j-1, dp));
    }
  
   return dp[i][j];

    }
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int dp[][] = new int[n][n];
         for(int row[] : dp){
            Arrays.fill(row,-1);
         }
        
     return help(s,0,s.length()-1, dp);   
    }
}