class Solution {
    public int maximumWealth(int[][] accounts) {
        int highest=0;
        for(int i=0;i<accounts.length;i++)
        {
            int sum=accounts[i][0];
            for(int j=1;j<accounts[i].length;j++)
             {
                sum=sum+accounts[i][j];
                
            }
            if(highest<sum)
            {
                highest=sum;
            }
        }
        return highest;
    }
}